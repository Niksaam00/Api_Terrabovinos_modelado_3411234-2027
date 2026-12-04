package com.terrabovino.backend.service;

import com.terrabovino.backend.dto.request.ControlFertilidadRequestDTO;
import com.terrabovino.backend.dto.response.ControlFertilidadResponseDTO;
import java.util.List;
public interface ControlFertilidadService {
    List<ControlFertilidadResponseDTO> obtenerTodos();
    ControlFertilidadResponseDTO obtenerPorId(Long id);
    ControlFertilidadResponseDTO crear(ControlFertilidadRequestDTO r);
    ControlFertilidadResponseDTO actualizar(Long id, ControlFertilidadRequestDTO r);
    void eliminar(Long id);
}
