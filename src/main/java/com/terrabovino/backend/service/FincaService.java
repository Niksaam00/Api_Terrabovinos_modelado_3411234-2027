package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.FincaRequestDTO;
import com.terrabovino.backend.dto.response.FincaResponseDTO;

public interface FincaService {
    List<FincaResponseDTO> obtenerTodas();
    FincaResponseDTO obtenerPorId(Long id);
    FincaResponseDTO guardar(FincaRequestDTO request);
    FincaResponseDTO actualizar(Long id, FincaRequestDTO request);
    void eliminar(Long id);
}
