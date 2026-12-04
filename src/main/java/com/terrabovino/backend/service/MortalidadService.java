package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.MortalidadRequestDTO;
import com.terrabovino.backend.dto.response.MortalidadResponseDTO;
public interface MortalidadService {
    List<MortalidadResponseDTO> obtenerTodos();
    MortalidadResponseDTO obtenerPorId(Long id);
    MortalidadResponseDTO crear(MortalidadRequestDTO r);
    MortalidadResponseDTO actualizar(Long id, MortalidadRequestDTO r);
    void eliminar(Long id);
}
