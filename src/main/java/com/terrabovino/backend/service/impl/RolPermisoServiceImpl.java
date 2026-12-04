package com.terrabovino.backend.service.impl;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.RolPermisoRequestDTO;
import com.terrabovino.backend.dto.response.RolPermisoResponseDTO;
import com.terrabovino.backend.model.RolPermiso;
import com.terrabovino.backend.model.RolPermisoId;
import com.terrabovino.backend.repository.RolPermisoRepository;
import com.terrabovino.backend.service.RolPermisoService;

import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class RolPermisoServiceImpl implements RolPermisoService {
private final RolPermisoRepository repo;
public List<RolPermisoResponseDTO> listar() { return repo.findAll().stream().map(this::convertir).toList(); }
public RolPermisoResponseDTO guardar(RolPermisoRequestDTO r) { var e=new RolPermiso(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public void eliminar(RolPermisoId id) { repo.deleteById(id); }
private void aplicar(RolPermiso e,RolPermisoRequestDTO r) {
        e.setRolId(r.getRolId());
        e.setPermisoId(r.getPermisoId());
        e.setConsultar(r.getConsultar());
        e.setRegistrar(r.getRegistrar());
        e.setEditar(r.getEditar());
        e.setAprobarExportar(r.getAprobarExportar());
}
private RolPermisoResponseDTO convertir(RolPermiso e) { var o=new RolPermisoResponseDTO();
        o.setRolId(e.getRolId());
        o.setPermisoId(e.getPermisoId());
        o.setConsultar(e.getConsultar());
        o.setRegistrar(e.getRegistrar());
        o.setEditar(e.getEditar());
        o.setAprobarExportar(e.getAprobarExportar());
return o; }
}
