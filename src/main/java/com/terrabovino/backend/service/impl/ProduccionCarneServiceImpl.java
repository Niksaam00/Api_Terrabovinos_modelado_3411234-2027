package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.ProduccionCarneRequestDTO;
import com.terrabovino.backend.dto.response.ProduccionCarneResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Bovino;
import com.terrabovino.backend.model.Lote;
import com.terrabovino.backend.model.ProduccionCarne;
import com.terrabovino.backend.repository.ProduccionCarneRepository;
import com.terrabovino.backend.service.ProduccionCarneService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class ProduccionCarneServiceImpl implements ProduccionCarneService {
    private final ProduccionCarneRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private ProduccionCarne buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<ProduccionCarneResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public ProduccionCarneResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public ProduccionCarneResponseDTO crear(ProduccionCarneRequestDTO r) { ProduccionCarne e = new ProduccionCarne(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public ProduccionCarneResponseDTO actualizar(Long id, ProduccionCarneRequestDTO r) { ProduccionCarne e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(ProduccionCarne e, ProduccionCarneRequestDTO r) {
        if (r.getBovinoId() != null && em.find(Bovino.class, r.getBovinoId()) == null) throw new ResourceNotFoundException("bovino_id no encontrado");
        e.setBovino(r.getBovinoId() == null ? null : em.find(Bovino.class, r.getBovinoId()));
        if (r.getLoteId() != null && em.find(Lote.class, r.getLoteId()) == null) throw new ResourceNotFoundException("lote_id no encontrado");
        e.setLote(r.getLoteId() == null ? null : em.find(Lote.class, r.getLoteId()));
        e.setFechaEvaluacion(r.getFechaEvaluacion());
        e.setPesoActualKg(r.getPesoActualKg());
        e.setPesoObjetivoKg(r.getPesoObjetivoKg());
        e.setGananciaMediaDiariaG(r.getGananciaMediaDiariaG());
        e.setRendimientoCanalEstimadoPct(r.getRendimientoCanalEstimadoPct());
    }
    private ProduccionCarneResponseDTO convertir(ProduccionCarne e) {
        ProduccionCarneResponseDTO out = new ProduccionCarneResponseDTO();
        out.setId(e.getId());
        out.setBovinoId(e.getBovino() == null ? null : e.getBovino().getId());
        out.setLoteId(e.getLote() == null ? null : e.getLote().getId());
        out.setFechaEvaluacion(e.getFechaEvaluacion());
        out.setPesoActualKg(e.getPesoActualKg());
        out.setPesoObjetivoKg(e.getPesoObjetivoKg());
        out.setGananciaMediaDiariaG(e.getGananciaMediaDiariaG());
        out.setRendimientoCanalEstimadoPct(e.getRendimientoCanalEstimadoPct());
        out.setCreatedAt(e.getCreatedAt());
        return out;
    }
}
