package com.terrabovino.backend.service.impl;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.CondicionClimaticaRequestDTO;
import com.terrabovino.backend.dto.response.CondicionClimaticaResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.CondicionClimatica;
import com.terrabovino.backend.repository.CondicionClimaticaRepository;
import com.terrabovino.backend.service.CondicionClimaticaService;

import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class CondicionClimaticaServiceImpl implements CondicionClimaticaService {
private final CondicionClimaticaRepository repo;
public List<CondicionClimaticaResponseDTO> listar() { return repo.findAll().stream().map(this::convertir).toList(); }
public CondicionClimaticaResponseDTO actualizar(Long id,CondicionClimaticaRequestDTO r) { var e=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Registro no encontrado")); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public CondicionClimaticaResponseDTO guardar(CondicionClimaticaRequestDTO r) { var e=new CondicionClimatica(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public void eliminar(Long id) { repo.deleteById(id); }
private void aplicar(CondicionClimatica e,CondicionClimaticaRequestDTO r) {
        e.setFincaId(r.getFincaId());
        e.setFechaRegistro(r.getFechaRegistro());
        e.setTemperaturaC(r.getTemperaturaC());
        e.setPrecipitacionMm(r.getPrecipitacionMm());
        e.setHumedadRelativaPct(r.getHumedadRelativaPct());
        e.setVelocidadVientoKmh(r.getVelocidadVientoKmh());
        e.setObservaciones(r.getObservaciones());
}
private CondicionClimaticaResponseDTO convertir(CondicionClimatica e) { var o=new CondicionClimaticaResponseDTO();
        o.setId(e.getId());
        o.setFincaId(e.getFincaId());
        o.setFechaRegistro(e.getFechaRegistro());
        o.setTemperaturaC(e.getTemperaturaC());
        o.setPrecipitacionMm(e.getPrecipitacionMm());
        o.setHumedadRelativaPct(e.getHumedadRelativaPct());
        o.setVelocidadVientoKmh(e.getVelocidadVientoKmh());
        o.setObservaciones(e.getObservaciones());
        o.setCreatedAt(e.getCreatedAt());
return o; }
}
