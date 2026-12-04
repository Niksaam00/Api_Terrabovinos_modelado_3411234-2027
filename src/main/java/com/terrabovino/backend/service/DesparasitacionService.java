package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.DesparasitacionRequestDTO;
import com.terrabovino.backend.dto.response.DesparasitacionResponseDTO;
public interface DesparasitacionService {
    List<DesparasitacionResponseDTO> obtenerTodos();
    DesparasitacionResponseDTO obtenerPorId(Long id);
    DesparasitacionResponseDTO crear(DesparasitacionRequestDTO r);
    DesparasitacionResponseDTO actualizar(Long id, DesparasitacionRequestDTO r);
    void eliminar(Long id);
}
