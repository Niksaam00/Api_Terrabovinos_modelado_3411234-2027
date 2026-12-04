package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.PartoRequestDTO;
import com.terrabovino.backend.dto.response.PartoResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Bovino;
import com.terrabovino.backend.model.Parto;
import com.terrabovino.backend.repository.PartoRepository;
import com.terrabovino.backend.service.PartoService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class PartoServiceImpl implements PartoService {
    private final PartoRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private Parto buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<PartoResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public PartoResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public PartoResponseDTO crear(PartoRequestDTO r) { Parto e = new Parto(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public PartoResponseDTO actualizar(Long id, PartoRequestDTO r) { Parto e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(Parto e, PartoRequestDTO r) {
        if (r.getHembraId() != null && em.find(Bovino.class, r.getHembraId()) == null) throw new ResourceNotFoundException("hembra_id no encontrado");
        e.setHembra(r.getHembraId() == null ? null : em.find(Bovino.class, r.getHembraId()));
        e.setFechaParto(r.getFechaParto());
        e.setTipoParto(r.getTipoParto() == null ? "Eutocico" : r.getTipoParto());
        e.setNumeroCrias(r.getNumeroCrias() == null ? 1 : r.getNumeroCrias());
        e.setCondicionMadre(r.getCondicionMadre() == null ? "Buena" : r.getCondicionMadre());
        e.setAsistenciaVeterinaria(r.getAsistenciaVeterinaria() == null ? false : r.getAsistenciaVeterinaria());
        e.setObservaciones(r.getObservaciones());
    }
    private PartoResponseDTO convertir(Parto e) {
        PartoResponseDTO out = new PartoResponseDTO();
        out.setId(e.getId());
        out.setCreatedAt(e.getCreatedAt());
        out.setHembraId(e.getHembra() == null ? null : e.getHembra().getId());
        out.setFechaParto(e.getFechaParto());
        out.setTipoParto(e.getTipoParto());
        out.setNumeroCrias(e.getNumeroCrias());
        out.setCondicionMadre(e.getCondicionMadre());
        out.setAsistenciaVeterinaria(e.getAsistenciaVeterinaria());
        out.setObservaciones(e.getObservaciones());
        return out;
    }
}
