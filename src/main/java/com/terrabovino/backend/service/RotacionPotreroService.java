package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.RotacionPotreroRequestDTO;
import com.terrabovino.backend.dto.response.RotacionPotreroResponseDTO;
public interface RotacionPotreroService {
    List<RotacionPotreroResponseDTO> obtenerTodos();
    RotacionPotreroResponseDTO obtenerPorId(Long id);
    RotacionPotreroResponseDTO crear(RotacionPotreroRequestDTO r);
    RotacionPotreroResponseDTO actualizar(Long id, RotacionPotreroRequestDTO r);
    void eliminar(Long id);
}
