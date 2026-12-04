package com.terrabovino.backend.service.impl;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.response.AuditoriaSistemaResponseDTO;
import com.terrabovino.backend.model.AuditoriaSistema;
import com.terrabovino.backend.repository.AuditoriaSistemaRepository;
import com.terrabovino.backend.service.AuditoriaSistemaService;

import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class AuditoriaSistemaServiceImpl implements AuditoriaSistemaService {
private final AuditoriaSistemaRepository repo;
public List<AuditoriaSistemaResponseDTO> listar() { return repo.findAll().stream().map(this::convertir).toList(); }
private AuditoriaSistemaResponseDTO convertir(AuditoriaSistema e) { var o=new AuditoriaSistemaResponseDTO();
        o.setId(e.getId());
        o.setUsuarioId(e.getUsuarioId());
        o.setFechaHora(e.getFechaHora());
        o.setEvento(e.getEvento());
        o.setModulo(e.getModulo());
        o.setOrigenIp(e.getOrigenIp());
        o.setDetalles(e.getDetalles());
return o; }
}
