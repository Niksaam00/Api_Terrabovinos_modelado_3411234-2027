package com.terrabovino.backend.service.impl;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.OtroProductoRequestDTO;
import com.terrabovino.backend.dto.response.OtroProductoResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.OtroProducto;
import com.terrabovino.backend.repository.OtroProductoRepository;
import com.terrabovino.backend.service.OtroProductoService;

import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class OtroProductoServiceImpl implements OtroProductoService {
private final OtroProductoRepository repo;
public List<OtroProductoResponseDTO> listar() { return repo.findAll().stream().map(this::convertir).toList(); }
public OtroProductoResponseDTO actualizar(Long id,OtroProductoRequestDTO r) { var e=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Registro no encontrado")); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public OtroProductoResponseDTO guardar(OtroProductoRequestDTO r) { var e=new OtroProducto(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public void eliminar(Long id) { repo.deleteById(id); }
private void aplicar(OtroProducto e,OtroProductoRequestDTO r) {
        e.setFincaId(r.getFincaId());
        e.setProductoNombre(r.getProductoNombre());
        e.setFechaRecoleccion(r.getFechaRecoleccion());
        e.setCantidad(r.getCantidad());
        e.setUnidadMedida(r.getUnidadMedida());
        e.setDestinoUso(r.getDestinoUso());
        e.setObservaciones(r.getObservaciones());
}
private OtroProductoResponseDTO convertir(OtroProducto e) { var o=new OtroProductoResponseDTO();
        o.setId(e.getId());
        o.setFincaId(e.getFincaId());
        o.setProductoNombre(e.getProductoNombre());
        o.setFechaRecoleccion(e.getFechaRecoleccion());
        o.setCantidad(e.getCantidad());
        o.setUnidadMedida(e.getUnidadMedida());
        o.setDestinoUso(e.getDestinoUso());
        o.setObservaciones(e.getObservaciones());
        o.setCreatedAt(e.getCreatedAt());
return o; }
}
