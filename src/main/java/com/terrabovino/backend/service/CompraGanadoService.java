package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.CompraGanadoRequestDTO;
import com.terrabovino.backend.dto.response.CompraGanadoResponseDTO;
public interface CompraGanadoService {
    List<CompraGanadoResponseDTO> obtenerTodos();
    CompraGanadoResponseDTO obtenerPorId(Long id);
    CompraGanadoResponseDTO crear(CompraGanadoRequestDTO r);
    CompraGanadoResponseDTO actualizar(Long id, CompraGanadoRequestDTO r);
    void eliminar(Long id);
}
