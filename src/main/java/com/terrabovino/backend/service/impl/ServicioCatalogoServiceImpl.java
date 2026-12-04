package com.terrabovino.backend.service.impl;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.ServicioCatalogoRequestDTO;
import com.terrabovino.backend.dto.response.ServicioCatalogoResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.ServicioCatalogo;
import com.terrabovino.backend.repository.ServicioCatalogoRepository;
import com.terrabovino.backend.service.ServicioCatalogoService;

import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class ServicioCatalogoServiceImpl implements ServicioCatalogoService {
private final ServicioCatalogoRepository repo;
public List<ServicioCatalogoResponseDTO> listar() { return repo.findAll().stream().map(this::convertir).toList(); }
public ServicioCatalogoResponseDTO actualizar(Long id,ServicioCatalogoRequestDTO r) { var e=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Registro no encontrado")); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public ServicioCatalogoResponseDTO guardar(ServicioCatalogoRequestDTO r) { var e=new ServicioCatalogo(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public void eliminar(Long id) { repo.deleteById(id); }
private void aplicar(ServicioCatalogo e,ServicioCatalogoRequestDTO r) {
        e.setNombreServicio(r.getNombreServicio());
        e.setCategoriaArea(r.getCategoriaArea());
        e.setDescripcion(r.getDescripcion());
        e.setTarifaEstimada(r.getTarifaEstimada());
        e.setDisponibilidad(r.getDisponibilidad());
}
private ServicioCatalogoResponseDTO convertir(ServicioCatalogo e) { var o=new ServicioCatalogoResponseDTO();
        o.setId(e.getId());
        o.setNombreServicio(e.getNombreServicio());
        o.setCategoriaArea(e.getCategoriaArea());
        o.setDescripcion(e.getDescripcion());
        o.setTarifaEstimada(e.getTarifaEstimada());
        o.setDisponibilidad(e.getDisponibilidad());
        o.setCreatedAt(e.getCreatedAt());
return o; }
}
