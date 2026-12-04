package com.terrabovino.backend.service;

import com.terrabovino.backend.dto.request.CompraInsumoRequestDTO;
import com.terrabovino.backend.dto.response.CompraInsumoResponseDTO;
import java.util.List;
public interface CompraInsumoService {
    List<CompraInsumoResponseDTO> obtenerTodos();
    CompraInsumoResponseDTO obtenerPorId(Long id);
    CompraInsumoResponseDTO crear(CompraInsumoRequestDTO r);
    CompraInsumoResponseDTO actualizar(Long id, CompraInsumoRequestDTO r);
    void eliminar(Long id);
}
