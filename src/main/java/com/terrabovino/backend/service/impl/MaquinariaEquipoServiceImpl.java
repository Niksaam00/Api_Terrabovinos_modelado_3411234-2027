package com.terrabovino.backend.service.impl;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.MaquinariaEquipoRequestDTO;
import com.terrabovino.backend.dto.response.MaquinariaEquipoResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.MaquinariaEquipo;
import com.terrabovino.backend.repository.MaquinariaEquipoRepository;
import com.terrabovino.backend.service.MaquinariaEquipoService;

import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class MaquinariaEquipoServiceImpl implements MaquinariaEquipoService {
private final MaquinariaEquipoRepository repo;
public List<MaquinariaEquipoResponseDTO> listar() { return repo.findAll().stream().map(this::convertir).toList(); }
public MaquinariaEquipoResponseDTO actualizar(Long id,MaquinariaEquipoRequestDTO r) { var e=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Registro no encontrado")); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public MaquinariaEquipoResponseDTO guardar(MaquinariaEquipoRequestDTO r) { var e=new MaquinariaEquipo(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public void eliminar(Long id) { repo.deleteById(id); }
private void aplicar(MaquinariaEquipo e,MaquinariaEquipoRequestDTO r) {
        e.setFincaId(r.getFincaId());
        e.setNombreEquipo(r.getNombreEquipo());
        e.setMarcaModelo(r.getMarcaModelo());
        e.setNumeroSerie(r.getNumeroSerie());
        e.setFechaAdquisicion(r.getFechaAdquisicion());
        e.setEstadoOperativo(r.getEstadoOperativo());
}
private MaquinariaEquipoResponseDTO convertir(MaquinariaEquipo e) { var o=new MaquinariaEquipoResponseDTO();
        o.setId(e.getId());
        o.setFincaId(e.getFincaId());
        o.setNombreEquipo(e.getNombreEquipo());
        o.setMarcaModelo(e.getMarcaModelo());
        o.setNumeroSerie(e.getNumeroSerie());
        o.setFechaAdquisicion(e.getFechaAdquisicion());
        o.setEstadoOperativo(e.getEstadoOperativo());
        o.setCreatedAt(e.getCreatedAt());
return o; }
}
