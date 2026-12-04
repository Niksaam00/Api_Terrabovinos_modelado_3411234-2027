package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.RegistroGastoRequestDTO;
import com.terrabovino.backend.dto.response.RegistroGastoResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Finca;
import com.terrabovino.backend.model.Proveedor;
import com.terrabovino.backend.model.RegistroGasto;
import com.terrabovino.backend.repository.RegistroGastoRepository;
import com.terrabovino.backend.service.RegistroGastoService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class RegistroGastoServiceImpl implements RegistroGastoService {
    private final RegistroGastoRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private RegistroGasto buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<RegistroGastoResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public RegistroGastoResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public RegistroGastoResponseDTO crear(RegistroGastoRequestDTO r) { RegistroGasto e = new RegistroGasto(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public RegistroGastoResponseDTO actualizar(Long id, RegistroGastoRequestDTO r) { RegistroGasto e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(RegistroGasto e, RegistroGastoRequestDTO r) {
        if (r.getFincaId() != null && em.find(Finca.class, r.getFincaId()) == null) throw new ResourceNotFoundException("finca_id no encontrado");
        e.setFinca(r.getFincaId() == null ? null : em.find(Finca.class, r.getFincaId()));
        e.setConcepto(r.getConcepto());
        e.setCategoria(r.getCategoria());
        e.setFechaGasto(r.getFechaGasto());
        e.setMonto(r.getMonto());
        if (r.getProveedorId() != null && em.find(Proveedor.class, r.getProveedorId()) == null) throw new ResourceNotFoundException("proveedor_id no encontrado");
        e.setProveedor(r.getProveedorId() == null ? null : em.find(Proveedor.class, r.getProveedorId()));
        e.setMetodoPago(r.getMetodoPago() == null ? "Efectivo" : r.getMetodoPago());
        e.setReferenciaComprobante(r.getReferenciaComprobante());
        e.setObservaciones(r.getObservaciones());
    }
    private RegistroGastoResponseDTO convertir(RegistroGasto e) {
        RegistroGastoResponseDTO out = new RegistroGastoResponseDTO();
        out.setId(e.getId());
        out.setFincaId(e.getFinca() == null ? null : e.getFinca().getId());
        out.setConcepto(e.getConcepto());
        out.setCategoria(e.getCategoria());
        out.setFechaGasto(e.getFechaGasto());
        out.setMonto(e.getMonto());
        out.setProveedorId(e.getProveedor() == null ? null : e.getProveedor().getId());
        out.setMetodoPago(e.getMetodoPago());
        out.setReferenciaComprobante(e.getReferenciaComprobante());
        out.setObservaciones(e.getObservaciones());
        out.setCreatedAt(e.getCreatedAt());
        return out;
    }
}
