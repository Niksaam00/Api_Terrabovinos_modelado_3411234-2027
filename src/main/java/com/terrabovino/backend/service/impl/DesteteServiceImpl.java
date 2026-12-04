package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.DesteteRequestDTO;
import com.terrabovino.backend.dto.response.DesteteResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Bovino;
import com.terrabovino.backend.model.Destete;
import com.terrabovino.backend.model.Lote;
import com.terrabovino.backend.repository.DesteteRepository;
import com.terrabovino.backend.service.DesteteService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class DesteteServiceImpl implements DesteteService {
    private final DesteteRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private Destete buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<DesteteResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public DesteteResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public DesteteResponseDTO crear(DesteteRequestDTO r) { Destete e = new Destete(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public DesteteResponseDTO actualizar(Long id, DesteteRequestDTO r) { Destete e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(Destete e, DesteteRequestDTO r) {
        if (r.getBovinoId() != null && em.find(Bovino.class, r.getBovinoId()) == null) throw new ResourceNotFoundException("bovino_id no encontrado");
        if (r.getMadreId() != null && em.find(Bovino.class, r.getMadreId()) == null) throw new ResourceNotFoundException("madre_id no encontrado");
        if (r.getLoteDestinoId() != null && em.find(Lote.class, r.getLoteDestinoId()) == null) throw new ResourceNotFoundException("lote_destino_id no encontrado");
        e.setBovino(r.getBovinoId() == null ? null : em.find(Bovino.class, r.getBovinoId()));
        e.setMadre(r.getMadreId() == null ? null : em.find(Bovino.class, r.getMadreId()));
        e.setFechaDestete(r.getFechaDestete());
        e.setPesoDesteteKg(r.getPesoDesteteKg());
        e.setEdadMeses(r.getEdadMeses());
        e.setLoteDestino(r.getLoteDestinoId() == null ? null : em.find(Lote.class, r.getLoteDestinoId()));
        e.setObservaciones(r.getObservaciones());
    }
    private DesteteResponseDTO convertir(Destete e) {
        DesteteResponseDTO out = new DesteteResponseDTO();
        out.setId(e.getId());
        out.setCreatedAt(e.getCreatedAt());
        out.setBovinoId(e.getBovino() == null ? null : e.getBovino().getId());
        out.setMadreId(e.getMadre() == null ? null : e.getMadre().getId());
        out.setFechaDestete(e.getFechaDestete());
        out.setPesoDesteteKg(e.getPesoDesteteKg());
        out.setEdadMeses(e.getEdadMeses());
        out.setLoteDestinoId(e.getLoteDestino() == null ? null : e.getLoteDestino().getId());
        out.setObservaciones(e.getObservaciones());
        return out;
    }
}
