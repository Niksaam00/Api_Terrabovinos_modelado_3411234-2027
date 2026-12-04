package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.ConsumoAguaRequestDTO;
import com.terrabovino.backend.dto.response.ConsumoAguaResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.ConsumoAgua;
import com.terrabovino.backend.model.Finca;
import com.terrabovino.backend.model.Lote;
import com.terrabovino.backend.model.Potrero;
import com.terrabovino.backend.repository.ConsumoAguaRepository;
import com.terrabovino.backend.service.ConsumoAguaService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class ConsumoAguaServiceImpl implements ConsumoAguaService {
    private final ConsumoAguaRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private ConsumoAgua buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<ConsumoAguaResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public ConsumoAguaResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public ConsumoAguaResponseDTO crear(ConsumoAguaRequestDTO r) { ConsumoAgua e = new ConsumoAgua(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public ConsumoAguaResponseDTO actualizar(Long id, ConsumoAguaRequestDTO r) { ConsumoAgua e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(ConsumoAgua e, ConsumoAguaRequestDTO r) {
        if (r.getFincaId() != null && em.find(Finca.class, r.getFincaId()) == null) throw new ResourceNotFoundException("finca_id no encontrado");
        e.setFinca(r.getFincaId() == null ? null : em.find(Finca.class, r.getFincaId()));
        if (r.getPotreroId() != null && em.find(Potrero.class, r.getPotreroId()) == null) throw new ResourceNotFoundException("potrero_id no encontrado");
        e.setPotrero(r.getPotreroId() == null ? null : em.find(Potrero.class, r.getPotreroId()));
        if (r.getLoteId() != null && em.find(Lote.class, r.getLoteId()) == null) throw new ResourceNotFoundException("lote_id no encontrado");
        e.setLote(r.getLoteId() == null ? null : em.find(Lote.class, r.getLoteId()));
        e.setFechaRegistro(r.getFechaRegistro());
        e.setLecturaMedidorM3(r.getLecturaMedidorM3());
        e.setConsumoDiarioLitros(r.getConsumoDiarioLitros());
        e.setCalidadAgua(r.getCalidadAgua() == null ? "Optima" : r.getCalidadAgua());
        e.setObservaciones(r.getObservaciones());
    }
    private ConsumoAguaResponseDTO convertir(ConsumoAgua e) {
        ConsumoAguaResponseDTO out = new ConsumoAguaResponseDTO();
        out.setId(e.getId());
        out.setFincaId(e.getFinca() == null ? null : e.getFinca().getId());
        out.setPotreroId(e.getPotrero() == null ? null : e.getPotrero().getId());
        out.setLoteId(e.getLote() == null ? null : e.getLote().getId());
        out.setFechaRegistro(e.getFechaRegistro());
        out.setLecturaMedidorM3(e.getLecturaMedidorM3());
        out.setConsumoDiarioLitros(e.getConsumoDiarioLitros());
        out.setCalidadAgua(e.getCalidadAgua());
        out.setObservaciones(e.getObservaciones());
        out.setCreatedAt(e.getCreatedAt());
        return out;
    }
}
