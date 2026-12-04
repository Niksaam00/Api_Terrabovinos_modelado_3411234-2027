package com.terrabovino.backend.service.impl;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.response.SesionActivaResponseDTO;
import com.terrabovino.backend.model.SesionActiva;
import com.terrabovino.backend.repository.SesionActivaRepository;
import com.terrabovino.backend.service.SesionActivaService;

import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class SesionActivaServiceImpl implements SesionActivaService {
private final SesionActivaRepository repo;
public List<SesionActivaResponseDTO> listar() { return repo.findAll().stream().map(this::convertir).toList(); }
private SesionActivaResponseDTO convertir(SesionActiva e) { var o=new SesionActivaResponseDTO();
        o.setId(e.getId());
        o.setUsuarioId(e.getUsuarioId());
        o.setIpOrigen(e.getIpOrigen());
        o.setDispositivoNavegador(e.getDispositivoNavegador());
        o.setFechaInicioSesion(e.getFechaInicioSesion());
        o.setUltimaActividad(e.getUltimaActividad());
        o.setEstadoSesion(e.getEstadoSesion());
return o; }
}
