package com.terrabovino.backend.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.ActividadRequestDTO;
import com.terrabovino.backend.dto.response.ActividadResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Actividad;
import com.terrabovino.backend.model.Finca;
import com.terrabovino.backend.model.Lote;
import com.terrabovino.backend.model.Potrero;
import com.terrabovino.backend.model.Usuario;
import com.terrabovino.backend.repository.ActividadRepository;
import com.terrabovino.backend.repository.FincaRepository;
import com.terrabovino.backend.repository.LoteRepository;
import com.terrabovino.backend.repository.PotreroRepository;
import com.terrabovino.backend.repository.UsuarioRepository;
import com.terrabovino.backend.service.ActividadService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class ActividadServiceImpl implements ActividadService {

    private final ActividadRepository actividadRepository;
    private final FincaRepository fincaRepository;
    private final LoteRepository loteRepository;
    private final PotreroRepository potreroRepository;
    private final UsuarioRepository usuarioRepository;

    @Override
    @Transactional(readOnly = true)
    public List<ActividadResponseDTO> obtenerTodas() {
        return actividadRepository.findAll().stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ActividadResponseDTO> obtenerPorFinca(Long fincaId) {
        return actividadRepository.findByFincaId(fincaId).stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ActividadResponseDTO crear(ActividadRequestDTO request) {
        Finca finca = fincaRepository.findById(request.getFincaId())
                .orElseThrow(() -> new ResourceNotFoundException("Finca no encontrada con ID: " + request.getFincaId()));

        Lote lote = request.getLoteId() == null ? null : loteRepository.findById(request.getLoteId()).orElseThrow(() -> new ResourceNotFoundException("Lote no encontrado"));
        Potrero potrero = request.getPotreroId() == null ? null : potreroRepository.findById(request.getPotreroId()).orElseThrow(() -> new ResourceNotFoundException("Potrero no encontrado"));
        Usuario responsable = request.getResponsableId() == null ? null : usuarioRepository.findById(request.getResponsableId()).orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
        if ((lote != null && !lote.getFinca().getId().equals(finca.getId())) || (potrero != null && !potrero.getFinca().getId().equals(finca.getId()))) throw new IllegalArgumentException("El lote y potrero deben pertenecer a la finca");
        Actividad actividad = Actividad.builder()
                .finca(finca)
                .lote(lote)
                .potrero(potrero)
                .responsable(responsable)
                .fechaCompletada("Completada".equals(request.getEstado()) ? LocalDateTime.now() : null)
                .codigoIdentificador(request.getCodigoIdentificador())
                .titulo(request.getTitulo())
                .categoria(request.getCategoria())
                .prioridad(request.getPrioridad() != null ? request.getPrioridad() : "Media")
                .fechaProgramada(request.getFechaProgramada())
                .horaInicio(request.getHoraInicio())
                .horaFin(request.getHoraFin())
                .ubicacion(request.getUbicacion())
                .estado(request.getEstado() != null ? request.getEstado() : "Pendiente")
                .observaciones(request.getObservaciones())
                .build();

        return convertirAResponseDTO(actividadRepository.save(actividad));
    }

    private ActividadResponseDTO convertirAResponseDTO(Actividad a) {
        return ActividadResponseDTO.builder()
                .id(a.getId())
                .fincaId(a.getFinca() != null ? a.getFinca().getId() : null)
                .fincaNombre(a.getFinca() != null ? a.getFinca().getNombre() : null)
                .codigoIdentificador(a.getCodigoIdentificador())
                .titulo(a.getTitulo())
                .categoria(a.getCategoria())
                .prioridad(a.getPrioridad())
                .fechaProgramada(a.getFechaProgramada())
                .horaInicio(a.getHoraInicio())
                .horaFin(a.getHoraFin())
                .ubicacion(a.getUbicacion())
                .potreroId(a.getPotrero() != null ? a.getPotrero().getId() : null)
                .loteId(a.getLote() != null ? a.getLote().getId() : null)
                .responsableId(a.getResponsable() != null ? a.getResponsable().getId() : null)
                .responsableNombre(a.getResponsable() != null ? a.getResponsable().getNombreCompleto() : null)
                .estado(a.getEstado())
                .observaciones(a.getObservaciones())
                .fechaCompletada(a.getFechaCompletada())
                .createdAt(a.getCreatedAt())
                .build();
    }
}
