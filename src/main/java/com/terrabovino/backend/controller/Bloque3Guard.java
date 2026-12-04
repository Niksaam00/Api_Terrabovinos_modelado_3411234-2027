package com.terrabovino.backend.controller;
import org.springframework.http.HttpStatus;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ResponseStatusException;

import jakarta.servlet.http.HttpServletRequest;
@Component
public class Bloque3Guard {
 private final JdbcTemplate db;
 public Bloque3Guard(JdbcTemplate db) {this.db=db;}
 public void admin(HttpServletRequest req) { var s=req.getSession(false); Object id=s==null?null:s.getAttribute("tbUsuarioId"); if(id==null || db.queryForObject("SELECT COUNT(*) FROM usuarios u JOIN roles r ON r.id=u.rol_id WHERE u.id=? AND u.estado='Activo' AND r.nombre='Administrador'",Integer.class,id)==0) throw new ResponseStatusException(HttpStatus.FORBIDDEN,"Requiere administrador; permisos por finca pendientes"); }
}
