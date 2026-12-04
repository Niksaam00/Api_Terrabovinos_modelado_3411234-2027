package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.PotreroRequestDTO;
import com.terrabovino.backend.dto.response.PotreroResponseDTO;

public interface PotreroService {
    PotreroResponseDTO actualizar(Long id, PotreroRequestDTO request);
    List<PotreroResponseDTO> obtenerTodos();
    List<PotreroResponseDTO> obtenerPorFinca(Long fincaId);
    PotreroResponseDTO crear(PotreroRequestDTO request);
}
