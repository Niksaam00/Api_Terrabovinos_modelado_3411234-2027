package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.InsumoRequestDTO;
import com.terrabovino.backend.dto.response.InsumoResponseDTO;
public interface InsumoService {
    List<InsumoResponseDTO> obtenerTodos();
    InsumoResponseDTO obtenerPorId(Long id);
    InsumoResponseDTO crear(InsumoRequestDTO r);
    InsumoResponseDTO actualizar(Long id, InsumoRequestDTO r);
    void eliminar(Long id);
}
