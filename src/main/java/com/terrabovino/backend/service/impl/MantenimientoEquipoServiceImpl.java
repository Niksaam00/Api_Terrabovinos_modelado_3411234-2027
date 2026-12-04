package com.terrabovino.backend.service.impl;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.MantenimientoEquipoRequestDTO;
import com.terrabovino.backend.dto.response.MantenimientoEquipoResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.MantenimientoEquipo;
import com.terrabovino.backend.repository.MantenimientoEquipoRepository;
import com.terrabovino.backend.service.MantenimientoEquipoService;

import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class MantenimientoEquipoServiceImpl implements MantenimientoEquipoService {
private final MantenimientoEquipoRepository repo;
public List<MantenimientoEquipoResponseDTO> listar() { return repo.findAll().stream().map(this::convertir).toList(); }
public MantenimientoEquipoResponseDTO actualizar(Long id,MantenimientoEquipoRequestDTO r) { var e=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Registro no encontrado")); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public MantenimientoEquipoResponseDTO guardar(MantenimientoEquipoRequestDTO r) { var e=new MantenimientoEquipo(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public void eliminar(Long id) { repo.deleteById(id); }
private void aplicar(MantenimientoEquipo e,MantenimientoEquipoRequestDTO r) {
        e.setEquipoId(r.getEquipoId());
        e.setTipoMantenimiento(r.getTipoMantenimiento());
        e.setFechaMantenimiento(r.getFechaMantenimiento());
        e.setDescripcionTrabajo(r.getDescripcionTrabajo());
        e.setCostoMantenimiento(r.getCostoMantenimiento());
        e.setTecnicoResponsable(r.getTecnicoResponsable());
}
private MantenimientoEquipoResponseDTO convertir(MantenimientoEquipo e) { var o=new MantenimientoEquipoResponseDTO();
        o.setId(e.getId());
        o.setEquipoId(e.getEquipoId());
        o.setTipoMantenimiento(e.getTipoMantenimiento());
        o.setFechaMantenimiento(e.getFechaMantenimiento());
        o.setDescripcionTrabajo(e.getDescripcionTrabajo());
        o.setCostoMantenimiento(e.getCostoMantenimiento());
        o.setTecnicoResponsable(e.getTecnicoResponsable());
        o.setCreatedAt(e.getCreatedAt());
return o; }
}
