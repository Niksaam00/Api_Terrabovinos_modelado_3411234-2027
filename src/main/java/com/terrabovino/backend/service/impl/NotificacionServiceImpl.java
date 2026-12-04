package com.terrabovino.backend.service.impl;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.NotificacionRequestDTO;
import com.terrabovino.backend.dto.response.NotificacionResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Notificacion;
import com.terrabovino.backend.repository.NotificacionRepository;
import com.terrabovino.backend.service.NotificacionService;

import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class NotificacionServiceImpl implements NotificacionService {
private final NotificacionRepository repo;
public List<NotificacionResponseDTO> listar() { return repo.findAll().stream().map(this::convertir).toList(); }
public NotificacionResponseDTO actualizar(Long id,NotificacionRequestDTO r) { var e=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Registro no encontrado")); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public NotificacionResponseDTO guardar(NotificacionRequestDTO r) { var e=new Notificacion(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public void eliminar(Long id) { repo.deleteById(id); }
private void aplicar(Notificacion e,NotificacionRequestDTO r) {
        e.setUsuarioId(r.getUsuarioId());
        e.setTitulo(r.getTitulo());
        e.setMensaje(r.getMensaje());
        e.setTipoAlerta(r.getTipoAlerta());
        e.setLeida(r.getLeida());
}
private NotificacionResponseDTO convertir(Notificacion e) { var o=new NotificacionResponseDTO();
        o.setId(e.getId());
        o.setUsuarioId(e.getUsuarioId());
        o.setTitulo(e.getTitulo());
        o.setMensaje(e.getMensaje());
        o.setTipoAlerta(e.getTipoAlerta());
        o.setLeida(e.getLeida());
        o.setFechaEnvio(e.getFechaEnvio());
        o.setCreatedAt(e.getCreatedAt());
return o; }
}
