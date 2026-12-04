package com.terrabovino.backend.service.impl;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.SolicitudServicioRequestDTO;
import com.terrabovino.backend.dto.response.SolicitudServicioResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.SolicitudServicio;
import com.terrabovino.backend.repository.SolicitudServicioRepository;
import com.terrabovino.backend.service.SolicitudServicioService;

import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class SolicitudServicioServiceImpl implements SolicitudServicioService {
private final SolicitudServicioRepository repo;
public List<SolicitudServicioResponseDTO> listar() { return repo.findAll().stream().map(this::convertir).toList(); }
public SolicitudServicioResponseDTO actualizar(Long id,SolicitudServicioRequestDTO r) { var e=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Registro no encontrado")); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public SolicitudServicioResponseDTO guardar(SolicitudServicioRequestDTO r) { var e=new SolicitudServicio(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public void eliminar(Long id) { repo.deleteById(id); }
private void aplicar(SolicitudServicio e,SolicitudServicioRequestDTO r) {
        e.setFincaId(r.getFincaId());
        e.setServicioId(r.getServicioId());
        e.setLoteId(r.getLoteId());
        e.setPrioridad(r.getPrioridad());
        e.setFechaSolicitada(r.getFechaSolicitada());
        e.setFranjaHoraria(r.getFranjaHoraria());
        e.setProfesionalAsignadoId(r.getProfesionalAsignadoId());
        e.setEstadoSolicitud(r.getEstadoSolicitud());
        e.setNotas(r.getNotas());
}
private SolicitudServicioResponseDTO convertir(SolicitudServicio e) { var o=new SolicitudServicioResponseDTO();
        o.setId(e.getId());
        o.setFincaId(e.getFincaId());
        o.setServicioId(e.getServicioId());
        o.setLoteId(e.getLoteId());
        o.setPrioridad(e.getPrioridad());
        o.setFechaSolicitada(e.getFechaSolicitada());
        o.setFranjaHoraria(e.getFranjaHoraria());
        o.setProfesionalAsignadoId(e.getProfesionalAsignadoId());
        o.setEstadoSolicitud(e.getEstadoSolicitud());
        o.setNotas(e.getNotas());
        o.setCreatedAt(e.getCreatedAt());
return o; }
}
