package com.terrabovino.backend.service.impl;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.response.CopiaSeguridadResponseDTO;
import com.terrabovino.backend.model.CopiaSeguridad;
import com.terrabovino.backend.repository.CopiaSeguridadRepository;
import com.terrabovino.backend.service.CopiaSeguridadService;

import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class CopiaSeguridadServiceImpl implements CopiaSeguridadService {
private final CopiaSeguridadRepository repo;
public List<CopiaSeguridadResponseDTO> listar() { return repo.findAll().stream().map(this::convertir).toList(); }
private CopiaSeguridadResponseDTO convertir(CopiaSeguridad e) { var o=new CopiaSeguridadResponseDTO();
        o.setId(e.getId());
        o.setNombreArchivo(e.getNombreArchivo());
        o.setTamanoMb(e.getTamanoMb());
        o.setFechaGeneracion(e.getFechaGeneracion());
        o.setTipoCopia(e.getTipoCopia());
        o.setEstado(e.getEstado());
        o.setCreatedAt(e.getCreatedAt());
return o; }
}
