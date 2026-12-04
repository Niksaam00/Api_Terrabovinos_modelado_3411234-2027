package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.InsumoRequestDTO;
import com.terrabovino.backend.dto.response.InsumoResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Finca;
import com.terrabovino.backend.model.Insumo;
import com.terrabovino.backend.repository.InsumoRepository;
import com.terrabovino.backend.service.InsumoService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class InsumoServiceImpl implements InsumoService {
    private final InsumoRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private Insumo buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<InsumoResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public InsumoResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public InsumoResponseDTO crear(InsumoRequestDTO r) { Insumo e = new Insumo(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public InsumoResponseDTO actualizar(Long id, InsumoRequestDTO r) { Insumo e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(Insumo e, InsumoRequestDTO r) {
        if (r.getFincaId() != null && em.find(Finca.class, r.getFincaId()) == null) throw new ResourceNotFoundException("finca_id no encontrado");
        e.setFinca(r.getFincaId() == null ? null : em.find(Finca.class, r.getFincaId()));
        e.setCodigoInsumo(r.getCodigoInsumo());
        e.setNombre(r.getNombre());
        e.setCategoria(r.getCategoria());
        e.setUnidadMedida(r.getUnidadMedida());
        e.setStockActual(r.getStockActual() == null ? new java.math.BigDecimal("0.00") : r.getStockActual());
        e.setStockMinimo(r.getStockMinimo() == null ? new java.math.BigDecimal("5.00") : r.getStockMinimo());
        e.setPrecioUnitario(r.getPrecioUnitario() == null ? new java.math.BigDecimal("0.00") : r.getPrecioUnitario());
        e.setFechaVencimiento(r.getFechaVencimiento());
        e.setLoteFabricante(r.getLoteFabricante());
    }
    private InsumoResponseDTO convertir(Insumo e) {
        InsumoResponseDTO out = new InsumoResponseDTO();
        out.setId(e.getId());
        out.setFincaId(e.getFinca() == null ? null : e.getFinca().getId());
        out.setCodigoInsumo(e.getCodigoInsumo());
        out.setNombre(e.getNombre());
        out.setCategoria(e.getCategoria());
        out.setUnidadMedida(e.getUnidadMedida());
        out.setStockActual(e.getStockActual());
        out.setStockMinimo(e.getStockMinimo());
        out.setPrecioUnitario(e.getPrecioUnitario());
        out.setFechaVencimiento(e.getFechaVencimiento());
        out.setLoteFabricante(e.getLoteFabricante());
        out.setCreatedAt(e.getCreatedAt());
        out.setUpdatedAt(e.getUpdatedAt());
        return out;
    }
}
