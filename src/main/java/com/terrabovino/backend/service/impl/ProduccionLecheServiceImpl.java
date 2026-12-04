package com.terrabovino.backend.service.impl;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.ProduccionLecheRequestDTO;
import com.terrabovino.backend.dto.response.ProduccionLecheResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Bovino;
import com.terrabovino.backend.model.ProduccionLeche;
import com.terrabovino.backend.model.Usuario;
import com.terrabovino.backend.repository.BovinoRepository;
import com.terrabovino.backend.repository.ProduccionLecheRepository;
import com.terrabovino.backend.repository.UsuarioRepository;
import com.terrabovino.backend.service.ProduccionLecheService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ProduccionLecheServiceImpl implements ProduccionLecheService {

    private final ProduccionLecheRepository produccionLecheRepository;
    private final BovinoRepository bovinoRepository;
    private final UsuarioRepository usuarioRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ProduccionLecheResponseDTO> obtenerTodas() {
        return produccionLecheRepository.findAll().stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProduccionLecheResponseDTO> obtenerPorBovino(Long bovinoId) {
        return produccionLecheRepository.findByBovinoId(bovinoId).stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ProduccionLecheResponseDTO registrarProduccion(ProduccionLecheRequestDTO request) {
        Bovino bovino = bovinoRepository.findById(request.getBovinoId())
                .orElseThrow(() -> new ResourceNotFoundException("Bovino no encontrado con ID: " + request.getBovinoId()));

        BigDecimal total = request.getLitrosManana().add(request.getLitrosTarde());
        Usuario responsable = request.getResponsableId() == null ? null : usuarioRepository.findById(request.getResponsableId()).orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));

        ProduccionLeche registro = ProduccionLeche.builder()
                .bovino(bovino)
                .responsable(responsable)
                .fechaOrdeno(request.getFechaOrdeno())
                .litrosManana(request.getLitrosManana())
                .litrosTarde(request.getLitrosTarde())
                .litrosTotal(total != null ? total : BigDecimal.ZERO)
                .grasaPorcentaje(request.getGrasaPorcentaje())
                .proteinaPorcentaje(request.getProteinaPorcentaje())
                .conteoCelulasSomaticas(request.getConteoCelulasSomaticas())
                .build();

        return convertirAResponseDTO(produccionLecheRepository.save(registro));
    }

    private ProduccionLecheResponseDTO convertirAResponseDTO(ProduccionLeche pl) {
        return ProduccionLecheResponseDTO.builder()
                .id(pl.getId())
                .bovinoId(pl.getBovino() != null ? pl.getBovino().getId() : null)
                .bovinoNumeroArete(pl.getBovino() != null ? pl.getBovino().getNumeroArete() : null)
                .bovinoNombre(pl.getBovino() != null ? pl.getBovino().getNombre() : null)
                .fechaOrdeno(pl.getFechaOrdeno())
                .litrosManana(pl.getLitrosManana())
                .litrosTarde(pl.getLitrosTarde())
                .litrosTotal(pl.getLitrosTotal())
                .grasaPorcentaje(pl.getGrasaPorcentaje())
                .proteinaPorcentaje(pl.getProteinaPorcentaje())
                .conteoCelulasSomaticas(pl.getConteoCelulasSomaticas())
                .responsableId(pl.getResponsable() != null ? pl.getResponsable().getId() : null)
                .responsableNombre(pl.getResponsable() != null ? pl.getResponsable().getNombreCompleto() : null)
                .createdAt(pl.getCreatedAt())
                .build();
    }
}
