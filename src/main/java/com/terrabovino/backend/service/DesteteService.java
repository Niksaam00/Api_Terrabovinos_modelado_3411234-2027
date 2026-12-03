package com.terrabovino.backend.service;

import com.terrabovino.backend.dto.request.DesteteRequestDTO;
import com.terrabovino.backend.dto.response.DesteteResponseDTO;
import java.util.List;
public interface DesteteService {
    List<DesteteResponseDTO> obtenerTodos();
    DesteteResponseDTO obtenerPorId(Long id);
    DesteteResponseDTO crear(DesteteRequestDTO r);
    DesteteResponseDTO actualizar(Long id, DesteteRequestDTO r);
    void eliminar(Long id);
}
