package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.CompraInsumoRequestDTO;
import com.terrabovino.backend.dto.response.CompraInsumoResponseDTO;
public interface CompraInsumoService {
    List<CompraInsumoResponseDTO> obtenerTodos();
    CompraInsumoResponseDTO obtenerPorId(Long id);
    CompraInsumoResponseDTO crear(CompraInsumoRequestDTO r);
    CompraInsumoResponseDTO actualizar(Long id, CompraInsumoRequestDTO r);
    void eliminar(Long id);
}
