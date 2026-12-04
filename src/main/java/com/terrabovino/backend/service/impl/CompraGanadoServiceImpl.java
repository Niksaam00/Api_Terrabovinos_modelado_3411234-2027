package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.CompraGanadoRequestDTO;
import com.terrabovino.backend.dto.response.CompraGanadoResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.CompraGanado;
import com.terrabovino.backend.model.Usuario;
import com.terrabovino.backend.repository.CompraGanadoRepository;
import com.terrabovino.backend.service.CompraGanadoService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class CompraGanadoServiceImpl implements CompraGanadoService {
    private final CompraGanadoRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private CompraGanado buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<CompraGanadoResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public CompraGanadoResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public CompraGanadoResponseDTO crear(CompraGanadoRequestDTO r) { CompraGanado e = new CompraGanado(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public CompraGanadoResponseDTO actualizar(Long id, CompraGanadoRequestDTO r) { CompraGanado e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(CompraGanado e, CompraGanadoRequestDTO r) {
        if (r.getProveedorId() != null && db.queryForObject("SELECT COUNT(*) FROM proveedores WHERE id = ?", Integer.class, r.getProveedorId()) == 0) throw new ResourceNotFoundException("proveedor_id no encontrado");
        if (r.getCompradorId() != null && em.find(Usuario.class, r.getCompradorId()) == null) throw new ResourceNotFoundException("comprador_id no encontrado");
        e.setProveedorId(r.getProveedorId());
        e.setFechaCompra(r.getFechaCompra());
        e.setCantidadCabezas(r.getCantidadCabezas());
        e.setPesoTotalKg(r.getPesoTotalKg());
        e.setPrecioPorKg(r.getPrecioPorKg());
        e.setValorTotal(r.getValorTotal());
        e.setGuiaSanitariaIca(r.getGuiaSanitariaIca());
        e.setComprador(r.getCompradorId() == null ? null : em.find(Usuario.class, r.getCompradorId()));
    }
    private CompraGanadoResponseDTO convertir(CompraGanado e) {
        CompraGanadoResponseDTO out = new CompraGanadoResponseDTO();
        out.setId(e.getId());
        out.setCreatedAt(e.getCreatedAt());
        out.setProveedorId(e.getProveedorId());
        out.setFechaCompra(e.getFechaCompra());
        out.setCantidadCabezas(e.getCantidadCabezas());
        out.setPesoTotalKg(e.getPesoTotalKg());
        out.setPrecioPorKg(e.getPrecioPorKg());
        out.setValorTotal(e.getValorTotal());
        out.setGuiaSanitariaIca(e.getGuiaSanitariaIca());
        out.setCompradorId(e.getComprador() == null ? null : e.getComprador().getId());
        return out;
    }
}
