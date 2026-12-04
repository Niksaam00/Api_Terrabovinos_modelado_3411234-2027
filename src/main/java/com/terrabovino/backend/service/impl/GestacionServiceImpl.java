package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.GestacionRequestDTO;
import com.terrabovino.backend.dto.response.GestacionResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Bovino;
import com.terrabovino.backend.model.Gestacion;
import com.terrabovino.backend.model.Usuario;
import com.terrabovino.backend.repository.GestacionRepository;
import com.terrabovino.backend.service.GestacionService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class GestacionServiceImpl implements GestacionService {
    private final GestacionRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private Gestacion buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<GestacionResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public GestacionResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public GestacionResponseDTO crear(GestacionRequestDTO r) { Gestacion e = new Gestacion(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public GestacionResponseDTO actualizar(Long id, GestacionRequestDTO r) { Gestacion e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(Gestacion e, GestacionRequestDTO r) {
        if (r.getHembraId() != null && em.find(Bovino.class, r.getHembraId()) == null) throw new ResourceNotFoundException("hembra_id no encontrado");
        if (r.getVeterinarioId() != null && em.find(Usuario.class, r.getVeterinarioId()) == null) throw new ResourceNotFoundException("veterinario_id no encontrado");
        e.setHembra(r.getHembraId() == null ? null : em.find(Bovino.class, r.getHembraId()));
        e.setFechaConfirmacion(r.getFechaConfirmacion());
        e.setMetodoDiagnostico(r.getMetodoDiagnostico());
        e.setDiasGestacionEstimados(r.getDiasGestacionEstimados());
        e.setFechaProbableParto(r.getFechaProbableParto());
        e.setVeterinario(r.getVeterinarioId() == null ? null : em.find(Usuario.class, r.getVeterinarioId()));
        e.setEstadoGestacion(r.getEstadoGestacion() == null ? "En Curso" : r.getEstadoGestacion());
    }
    private GestacionResponseDTO convertir(Gestacion e) {
        GestacionResponseDTO out = new GestacionResponseDTO();
        out.setId(e.getId());
        out.setCreatedAt(e.getCreatedAt());
        out.setHembraId(e.getHembra() == null ? null : e.getHembra().getId());
        out.setFechaConfirmacion(e.getFechaConfirmacion());
        out.setMetodoDiagnostico(e.getMetodoDiagnostico());
        out.setDiasGestacionEstimados(e.getDiasGestacionEstimados());
        out.setFechaProbableParto(e.getFechaProbableParto());
        out.setVeterinarioId(e.getVeterinario() == null ? null : e.getVeterinario().getId());
        out.setEstadoGestacion(e.getEstadoGestacion());
        return out;
    }
}
