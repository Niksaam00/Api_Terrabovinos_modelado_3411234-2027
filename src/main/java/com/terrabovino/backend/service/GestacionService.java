package com.terrabovino.backend.service;

import com.terrabovino.backend.dto.request.GestacionRequestDTO;
import com.terrabovino.backend.dto.response.GestacionResponseDTO;
import java.util.List;
public interface GestacionService {
    List<GestacionResponseDTO> obtenerTodos();
    GestacionResponseDTO obtenerPorId(Long id);
    GestacionResponseDTO crear(GestacionRequestDTO r);
    GestacionResponseDTO actualizar(Long id, GestacionRequestDTO r);
    void eliminar(Long id);
}
