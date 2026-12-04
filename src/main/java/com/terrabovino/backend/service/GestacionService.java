package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.GestacionRequestDTO;
import com.terrabovino.backend.dto.response.GestacionResponseDTO;
public interface GestacionService {
    List<GestacionResponseDTO> obtenerTodos();
    GestacionResponseDTO obtenerPorId(Long id);
    GestacionResponseDTO crear(GestacionRequestDTO r);
    GestacionResponseDTO actualizar(Long id, GestacionRequestDTO r);
    void eliminar(Long id);
}
