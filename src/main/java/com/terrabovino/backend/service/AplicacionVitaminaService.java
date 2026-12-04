package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.AplicacionVitaminaRequestDTO;
import com.terrabovino.backend.dto.response.AplicacionVitaminaResponseDTO;
public interface AplicacionVitaminaService {
    List<AplicacionVitaminaResponseDTO> obtenerTodos();
    AplicacionVitaminaResponseDTO obtenerPorId(Long id);
    AplicacionVitaminaResponseDTO crear(AplicacionVitaminaRequestDTO r);
    AplicacionVitaminaResponseDTO actualizar(Long id, AplicacionVitaminaRequestDTO r);
    void eliminar(Long id);
}
