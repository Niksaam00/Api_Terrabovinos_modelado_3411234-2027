package com.terrabovino.backend.service.impl;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.EventoCalendarioRequestDTO;
import com.terrabovino.backend.dto.response.EventoCalendarioResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.EventoCalendario;
import com.terrabovino.backend.repository.EventoCalendarioRepository;
import com.terrabovino.backend.service.EventoCalendarioService;

import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class EventoCalendarioServiceImpl implements EventoCalendarioService {
private final EventoCalendarioRepository repo;
public List<EventoCalendarioResponseDTO> listar() { return repo.findAll().stream().map(this::convertir).toList(); }
public EventoCalendarioResponseDTO actualizar(Long id,EventoCalendarioRequestDTO r) { var e=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Registro no encontrado")); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public EventoCalendarioResponseDTO guardar(EventoCalendarioRequestDTO r) { var e=new EventoCalendario(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public void eliminar(Long id) { repo.deleteById(id); }
private void aplicar(EventoCalendario e,EventoCalendarioRequestDTO r) {
        e.setFincaId(r.getFincaId());
        e.setTipoEvento(r.getTipoEvento());
        e.setTitulo(r.getTitulo());
        e.setFechaEvento(r.getFechaEvento());
        e.setBovinoId(r.getBovinoId());
        e.setLoteId(r.getLoteId());
        e.setResponsableId(r.getResponsableId());
        e.setEstadoRecordatorio(r.getEstadoRecordatorio());
}
private EventoCalendarioResponseDTO convertir(EventoCalendario e) { var o=new EventoCalendarioResponseDTO();
        o.setId(e.getId());
        o.setFincaId(e.getFincaId());
        o.setTipoEvento(e.getTipoEvento());
        o.setTitulo(e.getTitulo());
        o.setFechaEvento(e.getFechaEvento());
        o.setBovinoId(e.getBovinoId());
        o.setLoteId(e.getLoteId());
        o.setResponsableId(e.getResponsableId());
        o.setEstadoRecordatorio(e.getEstadoRecordatorio());
        o.setCreatedAt(e.getCreatedAt());
return o; }
}
