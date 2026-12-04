package com.terrabovino.backend.service.impl;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.CostoVeterinarioRequestDTO;
import com.terrabovino.backend.dto.response.CostoVeterinarioResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.CostoVeterinario;
import com.terrabovino.backend.repository.CostoVeterinarioRepository;
import com.terrabovino.backend.service.CostoVeterinarioService;

import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class CostoVeterinarioServiceImpl implements CostoVeterinarioService {
private final CostoVeterinarioRepository repo;
public List<CostoVeterinarioResponseDTO> listar() { return repo.findAll().stream().map(this::convertir).toList(); }
public CostoVeterinarioResponseDTO actualizar(Long id,CostoVeterinarioRequestDTO r) { var e=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Registro no encontrado")); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public CostoVeterinarioResponseDTO guardar(CostoVeterinarioRequestDTO r) { var e=new CostoVeterinario(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public void eliminar(Long id) { repo.deleteById(id); }
private void aplicar(CostoVeterinario e,CostoVeterinarioRequestDTO r) {
        e.setFincaId(r.getFincaId());
        e.setBovinoId(r.getBovinoId());
        e.setConceptoServicio(r.getConceptoServicio());
        e.setVeterinarioId(r.getVeterinarioId());
        e.setFechaServicio(r.getFechaServicio());
        e.setCostoTotal(r.getCostoTotal());
        e.setFacturaNumero(r.getFacturaNumero());
}
private CostoVeterinarioResponseDTO convertir(CostoVeterinario e) { var o=new CostoVeterinarioResponseDTO();
        o.setId(e.getId());
        o.setFincaId(e.getFincaId());
        o.setBovinoId(e.getBovinoId());
        o.setConceptoServicio(e.getConceptoServicio());
        o.setVeterinarioId(e.getVeterinarioId());
        o.setFechaServicio(e.getFechaServicio());
        o.setCostoTotal(e.getCostoTotal());
        o.setFacturaNumero(e.getFacturaNumero());
        o.setCreatedAt(e.getCreatedAt());
return o; }
}
