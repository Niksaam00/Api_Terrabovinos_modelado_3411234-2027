package com.terrabovino.backend.service;

import com.terrabovino.backend.dto.request.PartoRequestDTO;
import com.terrabovino.backend.dto.response.PartoResponseDTO;
import java.util.List;
public interface PartoService {
    List<PartoResponseDTO> obtenerTodos();
    PartoResponseDTO obtenerPorId(Long id);
    PartoResponseDTO crear(PartoRequestDTO r);
    PartoResponseDTO actualizar(Long id, PartoRequestDTO r);
    void eliminar(Long id);
}
