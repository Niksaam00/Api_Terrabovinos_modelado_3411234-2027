package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.AnalisisLaboratorioRequestDTO;
import com.terrabovino.backend.dto.response.AnalisisLaboratorioResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.AnalisisLaboratorio;
import com.terrabovino.backend.model.Bovino;
import com.terrabovino.backend.repository.AnalisisLaboratorioRepository;
import com.terrabovino.backend.service.AnalisisLaboratorioService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class AnalisisLaboratorioServiceImpl implements AnalisisLaboratorioService {
    private final AnalisisLaboratorioRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private AnalisisLaboratorio buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<AnalisisLaboratorioResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public AnalisisLaboratorioResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public AnalisisLaboratorioResponseDTO crear(AnalisisLaboratorioRequestDTO r) { AnalisisLaboratorio e = new AnalisisLaboratorio(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public AnalisisLaboratorioResponseDTO actualizar(Long id, AnalisisLaboratorioRequestDTO r) { AnalisisLaboratorio e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(AnalisisLaboratorio e, AnalisisLaboratorioRequestDTO r) {
        if (r.getBovinoId() != null && em.find(Bovino.class, r.getBovinoId()) == null) throw new ResourceNotFoundException("bovino_id no encontrado");
        e.setBovino(r.getBovinoId() == null ? null : em.find(Bovino.class, r.getBovinoId()));
        e.setTipoAnalisis(r.getTipoAnalisis());
        e.setFechaMuestreo(r.getFechaMuestreo());
        e.setLaboratorioNombre(r.getLaboratorioNombre());
        e.setResultadoDiagnostico(r.getResultadoDiagnostico());
        e.setArchivoResultadoUrl(r.getArchivoResultadoUrl());
    }
    private AnalisisLaboratorioResponseDTO convertir(AnalisisLaboratorio e) {
        AnalisisLaboratorioResponseDTO out = new AnalisisLaboratorioResponseDTO();
        out.setId(e.getId());
        out.setBovinoId(e.getBovino() == null ? null : e.getBovino().getId());
        out.setTipoAnalisis(e.getTipoAnalisis());
        out.setFechaMuestreo(e.getFechaMuestreo());
        out.setLaboratorioNombre(e.getLaboratorioNombre());
        out.setResultadoDiagnostico(e.getResultadoDiagnostico());
        out.setArchivoResultadoUrl(e.getArchivoResultadoUrl());
        out.setCreatedAt(e.getCreatedAt());
        return out;
    }
}
