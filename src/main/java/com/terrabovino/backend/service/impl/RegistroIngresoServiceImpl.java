package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.RegistroIngresoRequestDTO;
import com.terrabovino.backend.dto.response.RegistroIngresoResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Finca;
import com.terrabovino.backend.model.RegistroIngreso;
import com.terrabovino.backend.repository.RegistroIngresoRepository;
import com.terrabovino.backend.service.RegistroIngresoService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class RegistroIngresoServiceImpl implements RegistroIngresoService {
    private final RegistroIngresoRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private RegistroIngreso buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<RegistroIngresoResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public RegistroIngresoResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public RegistroIngresoResponseDTO crear(RegistroIngresoRequestDTO r) { RegistroIngreso e = new RegistroIngreso(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public RegistroIngresoResponseDTO actualizar(Long id, RegistroIngresoRequestDTO r) { RegistroIngreso e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(RegistroIngreso e, RegistroIngresoRequestDTO r) {
        if (r.getFincaId() != null && em.find(Finca.class, r.getFincaId()) == null) throw new ResourceNotFoundException("finca_id no encontrado");
        e.setFinca(r.getFincaId() == null ? null : em.find(Finca.class, r.getFincaId()));
        e.setConcepto(r.getConcepto());
        e.setCategoria(r.getCategoria());
        e.setFechaIngreso(r.getFechaIngreso());
        e.setMonto(r.getMonto());
        e.setMetodoPago(r.getMetodoPago() == null ? "Transferencia" : r.getMetodoPago());
        e.setReferenciaComprobante(r.getReferenciaComprobante());
        e.setObservaciones(r.getObservaciones());
    }
    private RegistroIngresoResponseDTO convertir(RegistroIngreso e) {
        RegistroIngresoResponseDTO out = new RegistroIngresoResponseDTO();
        out.setId(e.getId());
        out.setFincaId(e.getFinca() == null ? null : e.getFinca().getId());
        out.setConcepto(e.getConcepto());
        out.setCategoria(e.getCategoria());
        out.setFechaIngreso(e.getFechaIngreso());
        out.setMonto(e.getMonto());
        out.setMetodoPago(e.getMetodoPago());
        out.setReferenciaComprobante(e.getReferenciaComprobante());
        out.setObservaciones(e.getObservaciones());
        out.setCreatedAt(e.getCreatedAt());
        return out;
    }
}
