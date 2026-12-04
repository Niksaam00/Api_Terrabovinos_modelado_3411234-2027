package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.ControlFertilidadRequestDTO;
import com.terrabovino.backend.dto.response.ControlFertilidadResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Bovino;
import com.terrabovino.backend.model.ControlFertilidad;
import com.terrabovino.backend.model.Usuario;
import com.terrabovino.backend.repository.ControlFertilidadRepository;
import com.terrabovino.backend.service.ControlFertilidadService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class ControlFertilidadServiceImpl implements ControlFertilidadService {
    private final ControlFertilidadRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private ControlFertilidad buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<ControlFertilidadResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public ControlFertilidadResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public ControlFertilidadResponseDTO crear(ControlFertilidadRequestDTO r) { ControlFertilidad e = new ControlFertilidad(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public ControlFertilidadResponseDTO actualizar(Long id, ControlFertilidadRequestDTO r) { ControlFertilidad e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(ControlFertilidad e, ControlFertilidadRequestDTO r) {
        if (r.getHembraId() != null && em.find(Bovino.class, r.getHembraId()) == null) throw new ResourceNotFoundException("hembra_id no encontrado");
        e.setHembra(r.getHembraId() == null ? null : em.find(Bovino.class, r.getHembraId()));
        e.setFechaEvaluacion(r.getFechaEvaluacion());
        e.setCondicionUterina(r.getCondicionUterina());
        e.setEstadoOvario(r.getEstadoOvario());
        e.setAptaReproduccion(r.getAptaReproduccion() == null ? true : r.getAptaReproduccion());
        if (r.getVeterinarioId() != null && em.find(Usuario.class, r.getVeterinarioId()) == null) throw new ResourceNotFoundException("veterinario_id no encontrado");
        e.setVeterinario(r.getVeterinarioId() == null ? null : em.find(Usuario.class, r.getVeterinarioId()));
    }
    private ControlFertilidadResponseDTO convertir(ControlFertilidad e) {
        ControlFertilidadResponseDTO out = new ControlFertilidadResponseDTO();
        out.setId(e.getId());
        out.setHembraId(e.getHembra() == null ? null : e.getHembra().getId());
        out.setFechaEvaluacion(e.getFechaEvaluacion());
        out.setCondicionUterina(e.getCondicionUterina());
        out.setEstadoOvario(e.getEstadoOvario());
        out.setAptaReproduccion(e.getAptaReproduccion());
        out.setVeterinarioId(e.getVeterinario() == null ? null : e.getVeterinario().getId());
        out.setCreatedAt(e.getCreatedAt());
        return out;
    }
}
