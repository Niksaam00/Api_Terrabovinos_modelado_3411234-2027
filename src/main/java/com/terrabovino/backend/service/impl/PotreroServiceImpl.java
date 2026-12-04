package com.terrabovino.backend.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.PotreroRequestDTO;
import com.terrabovino.backend.dto.response.PotreroResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Finca;
import com.terrabovino.backend.model.Potrero;
import com.terrabovino.backend.repository.FincaRepository;
import com.terrabovino.backend.repository.PotreroRepository;
import com.terrabovino.backend.service.PotreroService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
@Transactional
public class PotreroServiceImpl implements PotreroService {

    private final PotreroRepository potreroRepository;
    private final FincaRepository fincaRepository;

    @Override
    @Transactional(readOnly = true)
    public List<PotreroResponseDTO> obtenerTodos() {
        return potreroRepository.findAll().stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<PotreroResponseDTO> obtenerPorFinca(Long fincaId) {
        return potreroRepository.findByFincaId(fincaId).stream()
                .map(this::convertirAResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public PotreroResponseDTO crear(PotreroRequestDTO request) {
        Finca finca = fincaRepository.findById(request.getFincaId())
                .orElseThrow(() -> new ResourceNotFoundException("Finca no encontrada con ID: " + request.getFincaId()));

        Potrero potrero = Potrero.builder()
                .finca(finca)
                .nombre(request.getNombre())
                .codigoPotrero(request.getCodigoPotrero())
                .areaHectareas(request.getAreaHectareas())
                .tipoPasto(request.getTipoPasto())
                .capacidadBovinos(request.getCapacidadBovinos())
                .estado(request.getEstado() != null ? request.getEstado() : "Disponible")
                .observaciones(request.getObservaciones())
                .build();

        return convertirAResponseDTO(potreroRepository.save(potrero));
    }

    @Override
    public PotreroResponseDTO actualizar(Long id, PotreroRequestDTO request) {
        Potrero p = potreroRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Potrero no encontrado"));
        // No se cambia la finca del potrero: podría dejar bovinos vinculados a otra finca.
        if (!p.getFinca().getId().equals(request.getFincaId())) throw new IllegalArgumentException("No se permite cambiar la finca de un potrero existente");
        p.setNombre(request.getNombre()); p.setCodigoPotrero(request.getCodigoPotrero()); p.setAreaHectareas(request.getAreaHectareas()); p.setTipoPasto(request.getTipoPasto()); p.setCapacidadBovinos(request.getCapacidadBovinos()); p.setObservaciones(request.getObservaciones());
        if(request.getEstado()!=null) p.setEstado(request.getEstado());
        return convertirAResponseDTO(potreroRepository.save(p));
    }
    private PotreroResponseDTO convertirAResponseDTO(Potrero p) {
        return PotreroResponseDTO.builder()
                .id(p.getId())
                .fincaId(p.getFinca() != null ? p.getFinca().getId() : null)
                .fincaNombre(p.getFinca() != null ? p.getFinca().getNombre() : null)
                .nombre(p.getNombre())
                .codigoPotrero(p.getCodigoPotrero())
                .areaHectareas(p.getAreaHectareas())
                .tipoPasto(p.getTipoPasto())
                .capacidadBovinos(p.getCapacidadBovinos())
                .estado(p.getEstado())
                .observaciones(p.getObservaciones())
                .createdAt(p.getCreatedAt())
                .updatedAt(p.getUpdatedAt())
                .build();
    }
}
