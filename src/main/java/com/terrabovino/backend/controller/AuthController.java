package com.terrabovino.backend.controller;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Map;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {
    private final JdbcTemplate db;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);
    public AuthController(JdbcTemplate db) { this.db=db; }
    public record Registro(String nombreCompleto,String correo,String documentoIdentidad,String telefono,String contrasena,Long fincaId) {}
    public record Login(String correo,String contrasena) {}
    public record Clave(String actual,String nueva) {}
    public record Perfil(String nombreCompleto,String correo,String documentoIdentidad,String telefono,Long fincaId) {}
    private static ResponseEntity<Map<String,String>> error(int code,String msg){return ResponseEntity.status(code).body(Map.of("message",msg));}
    private static boolean texto(String s,int max){return s!=null&&!s.isBlank()&&s.length()<=max;}
    private static boolean clave(String s){return s!=null&&s.length()>=8&&s.getBytes(StandardCharsets.UTF_8).length<=72;}
    private static Long usuario(HttpServletRequest r){HttpSession s=r.getSession(false);return s==null?null:(Long)s.getAttribute("tbUsuarioId");}
    private static boolean origen(HttpServletRequest r){String o=r.getHeader("Origin");return o==null||o.equals(r.getScheme()+"://"+r.getServerName()+((r.getServerPort()==80&&r.getScheme().equals("http"))||(r.getServerPort()==443&&r.getScheme().equals("https"))?"":":"+r.getServerPort()));}
    private static final String DATOS="SELECT u.id,u.nombre_completo AS nombreCompleto,u.correo,u.documento_identidad AS documentoIdentidad,u.telefono,u.finca_id AS fincaId,f.nombre AS fincaNombre,r.nombre AS rol,u.estado,u.created_at AS createdAt FROM usuarios u JOIN roles r ON r.id=u.rol_id LEFT JOIN fincas f ON f.id=u.finca_id";
    @PostMapping("/registro") @Transactional
    public ResponseEntity<?> registrar(@RequestBody Registro p,HttpServletRequest req){
        if(!origen(req))return error(403,"Origen no permitido");
        if(!texto(p.nombreCompleto(),100)||!texto(p.correo(),100)||!p.correo().matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")||!texto(p.documentoIdentidad(),30)||!clave(p.contrasena())||(p.telefono()!=null&&p.telefono().length()>20))return error(400,"Completa nombre, correo, documento y contraseña de 8 caracteres como mínimo (máximo 72 bytes)");
        String correo=p.correo().trim().toLowerCase(Locale.ROOT);
        if(db.queryForObject("SELECT COUNT(*) FROM usuarios WHERE correo=? OR documento_identidad=?",Integer.class,correo,p.documentoIdentidad().trim())>0)return error(409,"El correo o documento ya está registrado");
        if(p.fincaId()!=null&&usuario(req)==null)return error(403,"La finca se asigna desde una sesion iniciada");
        if(p.fincaId()!=null&&db.queryForObject("SELECT COUNT(*) FROM fincas WHERE id=?",Integer.class,p.fincaId())==0)return error(400,"La finca no existe");
        db.update("INSERT INTO roles(nombre,descripcion,estado) VALUES ('Ganadero','Rol predeterminado','Activo') ON DUPLICATE KEY UPDATE id=id");
        Long rol=db.queryForObject("SELECT id FROM roles WHERE nombre='Ganadero'",Long.class);
        try {db.update("INSERT INTO usuarios(nombre_completo,correo,documento_identidad,telefono,rol_id,finca_id,estado,password_hash) VALUES(?,?,?,?,?,?,?,?)",p.nombreCompleto().trim(),correo,p.documentoIdentidad().trim(),p.telefono(),rol,p.fincaId(),"Activo",encoder.encode(p.contrasena()));}
        catch(DataIntegrityViolationException ex){return error(409,"No se pudo registrar: correo/documento duplicado o datos incompatibles");}
        return ResponseEntity.status(201).body(Map.of("message","Usuario registrado"));
    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Login p,HttpServletRequest req){
        if(!origen(req))return error(403,"Origen no permitido");
        if(!texto(p.correo(),100)||p.contrasena()==null||p.contrasena().getBytes(StandardCharsets.UTF_8).length>72)return error(401,"Credenciales incorrectas");
        var rows=db.queryForList("SELECT id,password_hash,estado FROM usuarios WHERE correo=?",p.correo().trim().toLowerCase(Locale.ROOT));
        if(rows.size()!=1)return error(401,"Credenciales incorrectas");
        var u=rows.get(0); String hash=String.valueOf(u.get("password_hash"));
        if(!"Activo".equalsIgnoreCase(String.valueOf(u.get("estado")))||!encoder.matches(p.contrasena(),hash))return error(401,"Credenciales incorrectas o cuenta inactiva");
        HttpSession previous=req.getSession(false);if(previous!=null)previous.invalidate();
        HttpSession session=req.getSession(true);session.setAttribute("tbUsuarioId",((Number)u.get("id")).longValue());session.setMaxInactiveInterval(1800);
        return ResponseEntity.ok(Map.of("message","Sesión iniciada","redirect","/paneles/dashboard-ganadero.html"));
    }
    @GetMapping("/me") public ResponseEntity<?> me(HttpServletRequest req){Long id=usuario(req);if(id==null)return error(401,"Inicia sesión");var rows=db.queryForList(DATOS+" WHERE u.id=? AND u.estado='Activo'",id);return rows.isEmpty()?error(401,"Cuenta no disponible"):ResponseEntity.ok(rows.get(0));}
    @PostMapping("/logout") public ResponseEntity<?> logout(HttpServletRequest req){if(!origen(req))return error(403,"Origen no permitido");HttpSession s=req.getSession(false);if(s!=null)s.invalidate();return ResponseEntity.noContent().build();}
    @PostMapping("/contrasena") public ResponseEntity<?> cambiar(@RequestBody Clave p,HttpServletRequest req){if(!origen(req))return error(403,"Origen no permitido");Long id=usuario(req);if(id==null)return error(401,"Inicia sesión");if(!clave(p.nueva())||p.actual()==null||p.actual().getBytes(StandardCharsets.UTF_8).length>72)return error(400,"Contraseña nueva inválida");String hash=db.queryForObject("SELECT password_hash FROM usuarios WHERE id=?",String.class,id);if(!encoder.matches(p.actual(),hash))return error(400,"Contraseña actual incorrecta");db.update("UPDATE usuarios SET password_hash=? WHERE id=?",encoder.encode(p.nueva()),id);req.getSession(false).invalidate();return ResponseEntity.ok(Map.of("message","Contraseña actualizada; inicia sesión nuevamente"));}
    @PutMapping("/me")
    public ResponseEntity<?> actualizarPerfil(@RequestBody Perfil p,HttpServletRequest req){
        if(!origen(req))return error(403,"Origen no permitido");
        Long id=usuario(req);if(id==null)return error(401,"Inicia sesión");
        if(!texto(p.nombreCompleto(),100)||!texto(p.correo(),100)||!p.correo().matches("[^\\s@]+@[^\\s@]+\\.[^\\s@]+")||!texto(p.documentoIdentidad(),30)||(p.telefono()!=null&&p.telefono().length()>20))return error(400,"Verifica nombre, correo, documento y teléfono");
        if(p.fincaId()!=null&&db.queryForObject("SELECT COUNT(*) FROM fincas WHERE id=?",Integer.class,p.fincaId())==0)return error(400,"La finca no existe");
        try {db.update("UPDATE usuarios SET nombre_completo=?,correo=?,documento_identidad=?,telefono=?,finca_id=? WHERE id=?",p.nombreCompleto().trim(),p.correo().trim().toLowerCase(Locale.ROOT),p.documentoIdentidad().trim(),p.telefono(),p.fincaId(),id);}
        catch(DataIntegrityViolationException ex){return error(409,"Correo o documento duplicado");}
        return me(req);
    }
    @GetMapping("/usuarios") public ResponseEntity<?> usuarios(HttpServletRequest req){if(usuario(req)==null)return error(401,"Inicia sesión");return ResponseEntity.ok(db.queryForList("SELECT u.id,u.nombre_completo AS nombreCompleto,u.correo,u.estado,f.nombre AS fincaNombre,r.nombre AS rol FROM usuarios u JOIN roles r ON r.id=u.rol_id LEFT JOIN fincas f ON f.id=u.finca_id ORDER BY u.id DESC"));}
}
