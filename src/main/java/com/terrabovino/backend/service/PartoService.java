package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.PartoRequestDTO;
import com.terrabovino.backend.dto.response.PartoResponseDTO;
public interface PartoService {
    List<PartoResponseDTO> obtenerTodos();
    PartoResponseDTO obtenerPorId(Long id);
    PartoResponseDTO crear(PartoRequestDTO r);
    PartoResponseDTO actualizar(Long id, PartoRequestDTO r);
    void eliminar(Long id);
}
