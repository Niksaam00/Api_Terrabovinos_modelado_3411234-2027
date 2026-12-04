package com.terrabovino.backend.service;

import com.terrabovino.backend.dto.request.InsumoRequestDTO;
import com.terrabovino.backend.dto.response.InsumoResponseDTO;
import java.util.List;
public interface InsumoService {
    List<InsumoResponseDTO> obtenerTodos();
    InsumoResponseDTO obtenerPorId(Long id);
    InsumoResponseDTO crear(InsumoRequestDTO r);
    InsumoResponseDTO actualizar(Long id, InsumoRequestDTO r);
    void eliminar(Long id);
}
