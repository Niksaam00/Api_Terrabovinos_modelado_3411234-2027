package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.ControlVeterinarioRequestDTO;
import com.terrabovino.backend.dto.response.ControlVeterinarioResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Bovino;
import com.terrabovino.backend.model.ControlVeterinario;
import com.terrabovino.backend.model.Usuario;
import com.terrabovino.backend.repository.ControlVeterinarioRepository;
import com.terrabovino.backend.service.ControlVeterinarioService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class ControlVeterinarioServiceImpl implements ControlVeterinarioService {
    private final ControlVeterinarioRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private ControlVeterinario buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<ControlVeterinarioResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public ControlVeterinarioResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public ControlVeterinarioResponseDTO crear(ControlVeterinarioRequestDTO r) { ControlVeterinario e = new ControlVeterinario(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public ControlVeterinarioResponseDTO actualizar(Long id, ControlVeterinarioRequestDTO r) { ControlVeterinario e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(ControlVeterinario e, ControlVeterinarioRequestDTO r) {
        if (r.getBovinoId() != null && em.find(Bovino.class, r.getBovinoId()) == null) throw new ResourceNotFoundException("bovino_id no encontrado");
        if (r.getVeterinarioId() != null && em.find(Usuario.class, r.getVeterinarioId()) == null) throw new ResourceNotFoundException("veterinario_id no encontrado");
        e.setBovino(r.getBovinoId() == null ? null : em.find(Bovino.class, r.getBovinoId()));
        e.setFechaControl(r.getFechaControl());
        e.setTipoControl(r.getTipoControl());
        e.setHallazgosClinicos(r.getHallazgosClinicos());
        e.setRecomendaciones(r.getRecomendaciones());
        e.setVeterinario(r.getVeterinarioId() == null ? null : em.find(Usuario.class, r.getVeterinarioId()));
    }
    private ControlVeterinarioResponseDTO convertir(ControlVeterinario e) {
        ControlVeterinarioResponseDTO out = new ControlVeterinarioResponseDTO();
        out.setId(e.getId());
        out.setCreatedAt(e.getCreatedAt());
        out.setBovinoId(e.getBovino() == null ? null : e.getBovino().getId());
        out.setFechaControl(e.getFechaControl());
        out.setTipoControl(e.getTipoControl());
        out.setHallazgosClinicos(e.getHallazgosClinicos());
        out.setRecomendaciones(e.getRecomendaciones());
        out.setVeterinarioId(e.getVeterinario() == null ? null : e.getVeterinario().getId());
        return out;
    }
}
