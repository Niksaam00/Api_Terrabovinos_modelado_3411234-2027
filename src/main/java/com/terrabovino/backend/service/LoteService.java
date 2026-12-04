package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.LoteRequestDTO;
import com.terrabovino.backend.dto.response.LoteResponseDTO;

public interface LoteService {
    List<LoteResponseDTO> obtenerTodos();
    List<LoteResponseDTO> obtenerPorFinca(Long fincaId);
    LoteResponseDTO crear(LoteRequestDTO request);
}
