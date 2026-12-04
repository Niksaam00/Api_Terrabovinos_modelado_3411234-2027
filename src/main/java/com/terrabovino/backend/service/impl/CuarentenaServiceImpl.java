package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.CuarentenaRequestDTO;
import com.terrabovino.backend.dto.response.CuarentenaResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Bovino;
import com.terrabovino.backend.model.Cuarentena;
import com.terrabovino.backend.model.Usuario;
import com.terrabovino.backend.repository.CuarentenaRepository;
import com.terrabovino.backend.service.CuarentenaService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class CuarentenaServiceImpl implements CuarentenaService {
    private final CuarentenaRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private Cuarentena buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<CuarentenaResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public CuarentenaResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public CuarentenaResponseDTO crear(CuarentenaRequestDTO r) { Cuarentena e = new Cuarentena(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public CuarentenaResponseDTO actualizar(Long id, CuarentenaRequestDTO r) { Cuarentena e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(Cuarentena e, CuarentenaRequestDTO r) {
        if (r.getBovinoId() != null && em.find(Bovino.class, r.getBovinoId()) == null) throw new ResourceNotFoundException("bovino_id no encontrado");
        e.setBovino(r.getBovinoId() == null ? null : em.find(Bovino.class, r.getBovinoId()));
        e.setFechaIngreso(r.getFechaIngreso());
        e.setFechaSalidaPrevista(r.getFechaSalidaPrevista());
        e.setFechaSalidaReal(r.getFechaSalidaReal());
        e.setMotivoCuarentena(r.getMotivoCuarentena());
        e.setEstadoSanitario(r.getEstadoSanitario() == null ? "En Observacion" : r.getEstadoSanitario());
        if (r.getResponsableId() != null && em.find(Usuario.class, r.getResponsableId()) == null) throw new ResourceNotFoundException("responsable_id no encontrado");
        e.setResponsable(r.getResponsableId() == null ? null : em.find(Usuario.class, r.getResponsableId()));
    }
    private CuarentenaResponseDTO convertir(Cuarentena e) {
        CuarentenaResponseDTO out = new CuarentenaResponseDTO();
        out.setId(e.getId());
        out.setBovinoId(e.getBovino() == null ? null : e.getBovino().getId());
        out.setFechaIngreso(e.getFechaIngreso());
        out.setFechaSalidaPrevista(e.getFechaSalidaPrevista());
        out.setFechaSalidaReal(e.getFechaSalidaReal());
        out.setMotivoCuarentena(e.getMotivoCuarentena());
        out.setEstadoSanitario(e.getEstadoSanitario());
        out.setResponsableId(e.getResponsable() == null ? null : e.getResponsable().getId());
        out.setCreatedAt(e.getCreatedAt());
        return out;
    }
}
