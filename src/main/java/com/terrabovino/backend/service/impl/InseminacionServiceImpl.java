package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.InseminacionRequestDTO;
import com.terrabovino.backend.dto.response.InseminacionResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Bovino;
import com.terrabovino.backend.model.Inseminacion;
import com.terrabovino.backend.model.Usuario;
import com.terrabovino.backend.repository.InseminacionRepository;
import com.terrabovino.backend.service.InseminacionService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class InseminacionServiceImpl implements InseminacionService {
    private final InseminacionRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private Inseminacion buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<InseminacionResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public InseminacionResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public InseminacionResponseDTO crear(InseminacionRequestDTO r) { Inseminacion e = new Inseminacion(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public InseminacionResponseDTO actualizar(Long id, InseminacionRequestDTO r) { Inseminacion e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(Inseminacion e, InseminacionRequestDTO r) {
        if (r.getHembraId() != null && em.find(Bovino.class, r.getHembraId()) == null) throw new ResourceNotFoundException("hembra_id no encontrado");
        if (r.getTecnicoInseminadorId() != null && em.find(Usuario.class, r.getTecnicoInseminadorId()) == null) throw new ResourceNotFoundException("tecnico_inseminador_id no encontrado");
        e.setHembra(r.getHembraId() == null ? null : em.find(Bovino.class, r.getHembraId()));
        e.setCodigoPajillaToro(r.getCodigoPajillaToro());
        e.setRazaToro(r.getRazaToro());
        e.setFechaInseminacion(r.getFechaInseminacion());
        e.setTecnicoInseminador(r.getTecnicoInseminadorId() == null ? null : em.find(Usuario.class, r.getTecnicoInseminadorId()));
        e.setObservaciones(r.getObservaciones());
    }
    private InseminacionResponseDTO convertir(Inseminacion e) {
        InseminacionResponseDTO out = new InseminacionResponseDTO();
        out.setId(e.getId());
        out.setCreatedAt(e.getCreatedAt());
        out.setHembraId(e.getHembra() == null ? null : e.getHembra().getId());
        out.setCodigoPajillaToro(e.getCodigoPajillaToro());
        out.setRazaToro(e.getRazaToro());
        out.setFechaInseminacion(e.getFechaInseminacion());
        out.setTecnicoInseminadorId(e.getTecnicoInseminador() == null ? null : e.getTecnicoInseminador().getId());
        out.setObservaciones(e.getObservaciones());
        return out;
    }
}
