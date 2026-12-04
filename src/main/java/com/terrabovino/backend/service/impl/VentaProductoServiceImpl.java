package com.terrabovino.backend.service.impl;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.VentaProductoRequestDTO;
import com.terrabovino.backend.dto.response.VentaProductoResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.VentaProducto;
import com.terrabovino.backend.repository.VentaProductoRepository;
import com.terrabovino.backend.service.VentaProductoService;

import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class VentaProductoServiceImpl implements VentaProductoService {
private final VentaProductoRepository repo;
public List<VentaProductoResponseDTO> listar() { return repo.findAll().stream().map(this::convertir).toList(); }
public VentaProductoResponseDTO actualizar(Long id,VentaProductoRequestDTO r) { var e=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Registro no encontrado")); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public VentaProductoResponseDTO guardar(VentaProductoRequestDTO r) { var e=new VentaProducto(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public void eliminar(Long id) { repo.deleteById(id); }
private void aplicar(VentaProducto e,VentaProductoRequestDTO r) {
        e.setClienteId(r.getClienteId());
        e.setProducto(r.getProducto());
        e.setFechaVenta(r.getFechaVenta());
        e.setCantidad(r.getCantidad());
        e.setUnidadMedida(r.getUnidadMedida());
        e.setPrecioUnitario(r.getPrecioUnitario());
        e.setTotalFacturado(r.getTotalFacturado());
        e.setEstadoPago(r.getEstadoPago());
}
private VentaProductoResponseDTO convertir(VentaProducto e) { var o=new VentaProductoResponseDTO();
        o.setId(e.getId());
        o.setClienteId(e.getClienteId());
        o.setProducto(e.getProducto());
        o.setFechaVenta(e.getFechaVenta());
        o.setCantidad(e.getCantidad());
        o.setUnidadMedida(e.getUnidadMedida());
        o.setPrecioUnitario(e.getPrecioUnitario());
        o.setTotalFacturado(e.getTotalFacturado());
        o.setEstadoPago(e.getEstadoPago());
        o.setCreatedAt(e.getCreatedAt());
return o; }
}
