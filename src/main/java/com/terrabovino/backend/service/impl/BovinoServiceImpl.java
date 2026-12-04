package com.terrabovino.backend.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.BovinoRequestDTO;
import com.terrabovino.backend.dto.response.BovinoResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Bovino;
import com.terrabovino.backend.model.Finca;
import com.terrabovino.backend.model.Lote;
import com.terrabovino.backend.model.Potrero;
import com.terrabovino.backend.repository.BovinoRepository;
import com.terrabovino.backend.repository.FincaRepository;
import com.terrabovino.backend.repository.LoteRepository;
import com.terrabovino.backend.repository.PotreroRepository;
import com.terrabovino.backend.service.BovinoService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class BovinoServiceImpl implements BovinoService {

    private final BovinoRepository bovinoRepository;
    private final FincaRepository fincaRepository;
    private final LoteRepository loteRepository;
    private final PotreroRepository potreroRepository;

    @Override
    @Transactional(readOnly = true)
    public List<BovinoResponseDTO> obtenerTodos() {
        return bovinoRepository.findAll().stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<BovinoResponseDTO> obtenerPorFinca(Long fincaId) {
        return bovinoRepository.findByFincaId(fincaId).stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public BovinoResponseDTO obtenerPorId(Long id) {
        Bovino bovino = bovinoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bovino no encontrado con ID: " + id));
        return convertirAResponseDTO(bovino);
    }

    @Override
    public BovinoResponseDTO guardar(BovinoRequestDTO request) {
        Finca finca = fincaRepository.findById(request.getFincaId())
                .orElseThrow(() -> new ResourceNotFoundException("Finca no encontrada con ID: " + request.getFincaId()));

        Lote lote = request.getLoteId() != null ? loteRepository.findById(request.getLoteId()).orElseThrow(() -> new ResourceNotFoundException("Lote no encontrado")) : null;
        Potrero potrero = request.getPotreroId() != null ? potreroRepository.findById(request.getPotreroId()).orElseThrow(() -> new ResourceNotFoundException("Potrero no encontrado")) : null;
        comprobarFinca(finca, lote, potrero);

        Bovino bovino = Bovino.builder()
                .finca(finca)
                .lote(lote)
                .potrero(potrero)
                .numeroArete(request.getNumeroArete())
                .nombre(request.getNombre())
                .sexo(request.getSexo())
                .raza(request.getRaza())
                .fechaNacimiento(request.getFechaNacimiento())
                .pesoNacimientoKg(request.getPesoNacimientoKg())
                .proposito(request.getProposito())
                .estadoSalud(request.getEstadoSalud() != null ? request.getEstadoSalud() : "Sano")
                .estadoProductivo(request.getEstadoProductivo() != null ? request.getEstadoProductivo() : "Activo")
                .fotoUrl(request.getFotoUrl())
                .observaciones(request.getObservaciones())
                .build();

        return convertirAResponseDTO(bovinoRepository.save(bovino));
    }

    @Override
    public BovinoResponseDTO actualizar(Long id, BovinoRequestDTO request) {
        Bovino bovino = bovinoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bovino no encontrado con ID: " + id));

        Finca finca = fincaRepository.findById(request.getFincaId()).orElseThrow(() -> new ResourceNotFoundException("Finca no encontrada"));
        Lote lote = request.getLoteId() == null ? null : loteRepository.findById(request.getLoteId()).orElseThrow(() -> new ResourceNotFoundException("Lote no encontrado"));
        Potrero potrero = request.getPotreroId() == null ? null : potreroRepository.findById(request.getPotreroId()).orElseThrow(() -> new ResourceNotFoundException("Potrero no encontrado"));
        comprobarFinca(finca, lote, potrero);
        bovino.setFinca(finca);
        bovino.setLote(lote);
        bovino.setPotrero(potrero);
        bovino.setNumeroArete(request.getNumeroArete());
        bovino.setSexo(request.getSexo());
        bovino.setFechaNacimiento(request.getFechaNacimiento());
        bovino.setPesoNacimientoKg(request.getPesoNacimientoKg());
        bovino.setObservaciones(request.getObservaciones());
        if (request.getFotoUrl() != null) bovino.setFotoUrl(request.getFotoUrl());
        if (request.getNombre() != null) bovino.setNombre(request.getNombre());
        if (request.getRaza() != null) bovino.setRaza(request.getRaza());
        if (request.getProposito() != null) bovino.setProposito(request.getProposito());
        if (request.getEstadoSalud() != null) bovino.setEstadoSalud(request.getEstadoSalud());
        if (request.getEstadoProductivo() != null) bovino.setEstadoProductivo(request.getEstadoProductivo());

        return convertirAResponseDTO(bovinoRepository.save(bovino));
    }

    @Override
    public void eliminar(Long id) {
        if (!bovinoRepository.existsById(id)) {
            throw new ResourceNotFoundException("Bovino no encontrado con ID: " + id);
        }
        bovinoRepository.deleteById(id);
    }

    private void comprobarFinca(Finca finca,Lote lote,Potrero potrero) {
        if ((lote != null && !lote.getFinca().getId().equals(finca.getId())) || (potrero != null && !potrero.getFinca().getId().equals(finca.getId()))) throw new IllegalArgumentException("El lote y potrero deben pertenecer a la finca");
    }
    private BovinoResponseDTO convertirAResponseDTO(Bovino b) {
        return BovinoResponseDTO.builder()
                .id(b.getId())
                .fincaId(b.getFinca() != null ? b.getFinca().getId() : null)
                .fincaNombre(b.getFinca() != null ? b.getFinca().getNombre() : null)
                .loteId(b.getLote() != null ? b.getLote().getId() : null)
                .loteNombre(b.getLote() != null ? b.getLote().getNombre() : null)
                .potreroId(b.getPotrero() != null ? b.getPotrero().getId() : null)
                .potreroNombre(b.getPotrero() != null ? b.getPotrero().getNombre() : null)
                .numeroArete(b.getNumeroArete())
                .nombre(b.getNombre())
                .sexo(b.getSexo())
                .raza(b.getRaza())
                .fechaNacimiento(b.getFechaNacimiento())
                .pesoNacimientoKg(b.getPesoNacimientoKg())
                .proposito(b.getProposito())
                .estadoSalud(b.getEstadoSalud())
                .estadoProductivo(b.getEstadoProductivo())
                .fotoUrl(b.getFotoUrl())
                .observaciones(b.getObservaciones())
                .createdAt(b.getCreatedAt())
                .updatedAt(b.getUpdatedAt())
                .build();
    }
}
