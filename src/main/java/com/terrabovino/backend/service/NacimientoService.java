package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.NacimientoRequestDTO;
import com.terrabovino.backend.dto.response.NacimientoResponseDTO;
public interface NacimientoService {
    List<NacimientoResponseDTO> obtenerTodos();
    NacimientoResponseDTO obtenerPorId(Long id);
    NacimientoResponseDTO crear(NacimientoRequestDTO r);
    NacimientoResponseDTO actualizar(Long id, NacimientoRequestDTO r);
    void eliminar(Long id);
}
