package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.ControlFertilidadRequestDTO;
import com.terrabovino.backend.dto.response.ControlFertilidadResponseDTO;
public interface ControlFertilidadService {
    List<ControlFertilidadResponseDTO> obtenerTodos();
    ControlFertilidadResponseDTO obtenerPorId(Long id);
    ControlFertilidadResponseDTO crear(ControlFertilidadRequestDTO r);
    ControlFertilidadResponseDTO actualizar(Long id, ControlFertilidadRequestDTO r);
    void eliminar(Long id);
}
