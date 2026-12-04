package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.CompraInsumoRequestDTO;
import com.terrabovino.backend.dto.response.CompraInsumoResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.CompraInsumo;
import com.terrabovino.backend.model.Insumo;
import com.terrabovino.backend.model.Proveedor;
import com.terrabovino.backend.repository.CompraInsumoRepository;
import com.terrabovino.backend.service.CompraInsumoService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class CompraInsumoServiceImpl implements CompraInsumoService {
    private final CompraInsumoRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private CompraInsumo buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<CompraInsumoResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public CompraInsumoResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public CompraInsumoResponseDTO crear(CompraInsumoRequestDTO r) { CompraInsumo e = new CompraInsumo(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public CompraInsumoResponseDTO actualizar(Long id, CompraInsumoRequestDTO r) { CompraInsumo e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(CompraInsumo e, CompraInsumoRequestDTO r) {
        if (r.getProveedorId() != null && em.find(Proveedor.class, r.getProveedorId()) == null) throw new ResourceNotFoundException("proveedor_id no encontrado");
        e.setProveedor(r.getProveedorId() == null ? null : em.find(Proveedor.class, r.getProveedorId()));
        if (r.getInsumoId() != null && em.find(Insumo.class, r.getInsumoId()) == null) throw new ResourceNotFoundException("insumo_id no encontrado");
        e.setInsumo(r.getInsumoId() == null ? null : em.find(Insumo.class, r.getInsumoId()));
        e.setFechaCompra(r.getFechaCompra());
        e.setCantidad(r.getCantidad());
        e.setPrecioUnitario(r.getPrecioUnitario());
        e.setCostoTotal(r.getCostoTotal());
        e.setNumeroFactura(r.getNumeroFactura());
    }
    private CompraInsumoResponseDTO convertir(CompraInsumo e) {
        CompraInsumoResponseDTO out = new CompraInsumoResponseDTO();
        out.setId(e.getId());
        out.setProveedorId(e.getProveedor() == null ? null : e.getProveedor().getId());
        out.setInsumoId(e.getInsumo() == null ? null : e.getInsumo().getId());
        out.setFechaCompra(e.getFechaCompra());
        out.setCantidad(e.getCantidad());
        out.setPrecioUnitario(e.getPrecioUnitario());
        out.setCostoTotal(e.getCostoTotal());
        out.setNumeroFactura(e.getNumeroFactura());
        out.setCreatedAt(e.getCreatedAt());
        return out;
    }
}
