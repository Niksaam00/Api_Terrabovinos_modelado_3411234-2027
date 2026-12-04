package com.terrabovino.backend.service;

import com.terrabovino.backend.dto.request.RotacionPotreroRequestDTO;
import com.terrabovino.backend.dto.response.RotacionPotreroResponseDTO;
import java.util.List;
public interface RotacionPotreroService {
    List<RotacionPotreroResponseDTO> obtenerTodos();
    RotacionPotreroResponseDTO obtenerPorId(Long id);
    RotacionPotreroResponseDTO crear(RotacionPotreroRequestDTO r);
    RotacionPotreroResponseDTO actualizar(Long id, RotacionPotreroRequestDTO r);
    void eliminar(Long id);
}
