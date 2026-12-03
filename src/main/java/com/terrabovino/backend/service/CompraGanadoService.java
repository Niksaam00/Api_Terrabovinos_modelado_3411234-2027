package com.terrabovino.backend.service;

import com.terrabovino.backend.dto.request.CompraGanadoRequestDTO;
import com.terrabovino.backend.dto.response.CompraGanadoResponseDTO;
import java.util.List;
public interface CompraGanadoService {
    List<CompraGanadoResponseDTO> obtenerTodos();
    CompraGanadoResponseDTO obtenerPorId(Long id);
    CompraGanadoResponseDTO crear(CompraGanadoRequestDTO r);
    CompraGanadoResponseDTO actualizar(Long id, CompraGanadoRequestDTO r);
    void eliminar(Long id);
}
