package com.terrabovino.backend.service.impl;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.ConfiguracionSistemaRequestDTO;
import com.terrabovino.backend.dto.response.ConfiguracionSistemaResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.ConfiguracionSistema;
import com.terrabovino.backend.repository.ConfiguracionSistemaRepository;
import com.terrabovino.backend.service.ConfiguracionSistemaService;

import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class ConfiguracionSistemaServiceImpl implements ConfiguracionSistemaService {
private final ConfiguracionSistemaRepository repo;
public List<ConfiguracionSistemaResponseDTO> listar() { return repo.findAll().stream().map(this::convertir).toList(); }
public ConfiguracionSistemaResponseDTO actualizar(Long id,ConfiguracionSistemaRequestDTO r) { var e=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Registro no encontrado")); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public ConfiguracionSistemaResponseDTO guardar(ConfiguracionSistemaRequestDTO r) { var e=new ConfiguracionSistema(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public void eliminar(Long id) { repo.deleteById(id); }
private void aplicar(ConfiguracionSistema e,ConfiguracionSistemaRequestDTO r) {
        e.setFincaId(r.getFincaId());
        e.setNombreSistema(r.getNombreSistema());
        e.setZonaHoraria(r.getZonaHoraria());
        e.setMoneda(r.getMoneda());
        e.setUnidadPeso(r.getUnidadPeso());
        e.setUnidadLeche(r.getUnidadLeche());
        e.setUnidadArea(r.getUnidadArea());
        e.setDiasDescansoPotrero(r.getDiasDescansoPotrero());
        e.setDiasGestacionEsperada(r.getDiasGestacionEsperada());
        e.setDiasAlertaVencimiento(r.getDiasAlertaVencimiento());
        e.setMinutosInactividadSesion(r.getMinutosInactividadSesion());
        e.setAlertaRetiroMedicamento(r.getAlertaRetiroMedicamento());
        e.setCopiasSeguridadAuto(r.getCopiasSeguridadAuto());
}
private ConfiguracionSistemaResponseDTO convertir(ConfiguracionSistema e) { var o=new ConfiguracionSistemaResponseDTO();
        o.setId(e.getId());
        o.setFincaId(e.getFincaId());
        o.setNombreSistema(e.getNombreSistema());
        o.setZonaHoraria(e.getZonaHoraria());
        o.setMoneda(e.getMoneda());
        o.setUnidadPeso(e.getUnidadPeso());
        o.setUnidadLeche(e.getUnidadLeche());
        o.setUnidadArea(e.getUnidadArea());
        o.setDiasDescansoPotrero(e.getDiasDescansoPotrero());
        o.setDiasGestacionEsperada(e.getDiasGestacionEsperada());
        o.setDiasAlertaVencimiento(e.getDiasAlertaVencimiento());
        o.setMinutosInactividadSesion(e.getMinutosInactividadSesion());
        o.setAlertaRetiroMedicamento(e.getAlertaRetiroMedicamento());
        o.setCopiasSeguridadAuto(e.getCopiasSeguridadAuto());
        o.setUpdatedAt(e.getUpdatedAt());
return o; }
}
