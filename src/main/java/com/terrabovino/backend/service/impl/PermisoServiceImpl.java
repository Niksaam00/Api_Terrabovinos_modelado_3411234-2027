package com.terrabovino.backend.service.impl;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.PermisoRequestDTO;
import com.terrabovino.backend.dto.response.PermisoResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Permiso;
import com.terrabovino.backend.repository.PermisoRepository;
import com.terrabovino.backend.service.PermisoService;

import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class PermisoServiceImpl implements PermisoService {
private final PermisoRepository repo;
public List<PermisoResponseDTO> listar() { return repo.findAll().stream().map(this::convertir).toList(); }
public PermisoResponseDTO actualizar(Long id,PermisoRequestDTO r) { var e=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Registro no encontrado")); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public PermisoResponseDTO guardar(PermisoRequestDTO r) { var e=new Permiso(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public void eliminar(Long id) { repo.deleteById(id); }
private void aplicar(Permiso e,PermisoRequestDTO r) {
        e.setModulo(r.getModulo());
        e.setClave(r.getClave());
        e.setAccion(r.getAccion());
        e.setDescripcion(r.getDescripcion());
}
private PermisoResponseDTO convertir(Permiso e) { var o=new PermisoResponseDTO();
        o.setId(e.getId());
        o.setModulo(e.getModulo());
        o.setClave(e.getClave());
        o.setAccion(e.getAccion());
        o.setDescripcion(e.getDescripcion());
        o.setCreatedAt(e.getCreatedAt());
return o; }
}
