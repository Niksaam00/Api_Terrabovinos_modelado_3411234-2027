package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.ActividadRequestDTO;
import com.terrabovino.backend.dto.response.ActividadResponseDTO;

public interface ActividadService {
    List<ActividadResponseDTO> obtenerTodas();
    List<ActividadResponseDTO> obtenerPorFinca(Long fincaId);
    ActividadResponseDTO crear(ActividadRequestDTO request);
}
