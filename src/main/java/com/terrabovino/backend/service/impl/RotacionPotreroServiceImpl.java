package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.RotacionPotreroRequestDTO;
import com.terrabovino.backend.dto.response.RotacionPotreroResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Lote;
import com.terrabovino.backend.model.Potrero;
import com.terrabovino.backend.model.RotacionPotrero;
import com.terrabovino.backend.model.Usuario;
import com.terrabovino.backend.repository.RotacionPotreroRepository;
import com.terrabovino.backend.service.RotacionPotreroService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class RotacionPotreroServiceImpl implements RotacionPotreroService {
    private final RotacionPotreroRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private RotacionPotrero buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<RotacionPotreroResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public RotacionPotreroResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public RotacionPotreroResponseDTO crear(RotacionPotreroRequestDTO r) { RotacionPotrero e = new RotacionPotrero(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public RotacionPotreroResponseDTO actualizar(Long id, RotacionPotreroRequestDTO r) { RotacionPotrero e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(RotacionPotrero e, RotacionPotreroRequestDTO r) {
        if (r.getPotreroId() != null && em.find(Potrero.class, r.getPotreroId()) == null) throw new ResourceNotFoundException("potrero_id no encontrado");
        if (r.getLoteId() != null && em.find(Lote.class, r.getLoteId()) == null) throw new ResourceNotFoundException("lote_id no encontrado");
        if (r.getResponsableId() != null && em.find(Usuario.class, r.getResponsableId()) == null) throw new ResourceNotFoundException("responsable_id no encontrado");
        e.setPotrero(r.getPotreroId() == null ? null : em.find(Potrero.class, r.getPotreroId()));
        e.setLote(r.getLoteId() == null ? null : em.find(Lote.class, r.getLoteId()));
        e.setFechaEntrada(r.getFechaEntrada());
        e.setFechaSalidaProgramada(r.getFechaSalidaProgramada());
        e.setFechaSalidaReal(r.getFechaSalidaReal());
        e.setDiasOcupacion(r.getDiasOcupacion());
        e.setDiasDescansoRequeridos(r.getDiasDescansoRequeridos() == null ? 30 : r.getDiasDescansoRequeridos());
        e.setEstadoPastoEntrada(r.getEstadoPastoEntrada());
        e.setEstadoPastoSalida(r.getEstadoPastoSalida());
        e.setResponsable(r.getResponsableId() == null ? null : em.find(Usuario.class, r.getResponsableId()));
    }
    private RotacionPotreroResponseDTO convertir(RotacionPotrero e) {
        RotacionPotreroResponseDTO out = new RotacionPotreroResponseDTO();
        out.setId(e.getId());
        out.setCreatedAt(e.getCreatedAt());
        out.setPotreroId(e.getPotrero() == null ? null : e.getPotrero().getId());
        out.setLoteId(e.getLote() == null ? null : e.getLote().getId());
        out.setFechaEntrada(e.getFechaEntrada());
        out.setFechaSalidaProgramada(e.getFechaSalidaProgramada());
        out.setFechaSalidaReal(e.getFechaSalidaReal());
        out.setDiasOcupacion(e.getDiasOcupacion());
        out.setDiasDescansoRequeridos(e.getDiasDescansoRequeridos());
        out.setEstadoPastoEntrada(e.getEstadoPastoEntrada());
        out.setEstadoPastoSalida(e.getEstadoPastoSalida());
        out.setResponsableId(e.getResponsable() == null ? null : e.getResponsable().getId());
        return out;
    }
}
