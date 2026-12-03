package com.terrabovino.backend.service;

import com.terrabovino.backend.dto.request.AplicacionVitaminaRequestDTO;
import com.terrabovino.backend.dto.response.AplicacionVitaminaResponseDTO;
import java.util.List;
public interface AplicacionVitaminaService {
    List<AplicacionVitaminaResponseDTO> obtenerTodos();
    AplicacionVitaminaResponseDTO obtenerPorId(Long id);
    AplicacionVitaminaResponseDTO crear(AplicacionVitaminaRequestDTO r);
    AplicacionVitaminaResponseDTO actualizar(Long id, AplicacionVitaminaRequestDTO r);
    void eliminar(Long id);
}
