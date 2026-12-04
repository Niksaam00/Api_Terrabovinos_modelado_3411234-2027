package com.terrabovino.backend.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.MovimientoGanadoRequestDTO;
import com.terrabovino.backend.dto.response.MovimientoGanadoResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Bovino;
import com.terrabovino.backend.model.Lote;
import com.terrabovino.backend.model.MovimientoGanado;
import com.terrabovino.backend.model.Potrero;
import com.terrabovino.backend.model.Usuario;
import com.terrabovino.backend.repository.MovimientoGanadoRepository;
import com.terrabovino.backend.service.MovimientoGanadoService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class MovimientoGanadoServiceImpl implements MovimientoGanadoService {
    private final MovimientoGanadoRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private MovimientoGanado buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<MovimientoGanadoResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public MovimientoGanadoResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public MovimientoGanadoResponseDTO crear(MovimientoGanadoRequestDTO r) { MovimientoGanado e = new MovimientoGanado(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public MovimientoGanadoResponseDTO actualizar(Long id, MovimientoGanadoRequestDTO r) { MovimientoGanado e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(MovimientoGanado e, MovimientoGanadoRequestDTO r) {
        if (r.getBovinoId() != null && em.find(Bovino.class, r.getBovinoId()) == null) throw new ResourceNotFoundException("bovino_id no encontrado");
        if (r.getPotreroOrigenId() != null && em.find(Potrero.class, r.getPotreroOrigenId()) == null) throw new ResourceNotFoundException("potrero_origen_id no encontrado");
        if (r.getPotreroDestinoId() != null && em.find(Potrero.class, r.getPotreroDestinoId()) == null) throw new ResourceNotFoundException("potrero_destino_id no encontrado");
        if (r.getLoteOrigenId() != null && em.find(Lote.class, r.getLoteOrigenId()) == null) throw new ResourceNotFoundException("lote_origen_id no encontrado");
        if (r.getLoteDestinoId() != null && em.find(Lote.class, r.getLoteDestinoId()) == null) throw new ResourceNotFoundException("lote_destino_id no encontrado");
        if (r.getResponsableId() != null && em.find(Usuario.class, r.getResponsableId()) == null) throw new ResourceNotFoundException("responsable_id no encontrado");
        e.setBovino(r.getBovinoId() == null ? null : em.find(Bovino.class, r.getBovinoId()));
        e.setTipoMovimiento(r.getTipoMovimiento());
        e.setPotreroOrigen(r.getPotreroOrigenId() == null ? null : em.find(Potrero.class, r.getPotreroOrigenId()));
        e.setPotreroDestino(r.getPotreroDestinoId() == null ? null : em.find(Potrero.class, r.getPotreroDestinoId()));
        e.setLoteOrigen(r.getLoteOrigenId() == null ? null : em.find(Lote.class, r.getLoteOrigenId()));
        e.setLoteDestino(r.getLoteDestinoId() == null ? null : em.find(Lote.class, r.getLoteDestinoId()));
        e.setFechaMovimiento(r.getFechaMovimiento() == null ? LocalDateTime.now() : r.getFechaMovimiento());
        e.setMotivo(r.getMotivo());
        e.setResponsable(r.getResponsableId() == null ? null : em.find(Usuario.class, r.getResponsableId()));
    }
    private MovimientoGanadoResponseDTO convertir(MovimientoGanado e) {
        MovimientoGanadoResponseDTO out = new MovimientoGanadoResponseDTO();
        out.setId(e.getId());
        out.setCreatedAt(e.getCreatedAt());
        out.setBovinoId(e.getBovino() == null ? null : e.getBovino().getId());
        out.setTipoMovimiento(e.getTipoMovimiento());
        out.setPotreroOrigenId(e.getPotreroOrigen() == null ? null : e.getPotreroOrigen().getId());
        out.setPotreroDestinoId(e.getPotreroDestino() == null ? null : e.getPotreroDestino().getId());
        out.setLoteOrigenId(e.getLoteOrigen() == null ? null : e.getLoteOrigen().getId());
        out.setLoteDestinoId(e.getLoteDestino() == null ? null : e.getLoteDestino().getId());
        out.setFechaMovimiento(e.getFechaMovimiento());
        out.setMotivo(e.getMotivo());
        out.setResponsableId(e.getResponsable() == null ? null : e.getResponsable().getId());
        return out;
    }
}
