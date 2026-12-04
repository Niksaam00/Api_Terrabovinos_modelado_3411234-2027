package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.InseminacionRequestDTO;
import com.terrabovino.backend.dto.response.InseminacionResponseDTO;
public interface InseminacionService {
    List<InseminacionResponseDTO> obtenerTodos();
    InseminacionResponseDTO obtenerPorId(Long id);
    InseminacionResponseDTO crear(InseminacionRequestDTO r);
    InseminacionResponseDTO actualizar(Long id, InseminacionRequestDTO r);
    void eliminar(Long id);
}
