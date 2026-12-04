package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.ConsumoAguaRequestDTO;
import com.terrabovino.backend.dto.response.ConsumoAguaResponseDTO;
public interface ConsumoAguaService {
    List<ConsumoAguaResponseDTO> obtenerTodos();
    ConsumoAguaResponseDTO obtenerPorId(Long id);
    ConsumoAguaResponseDTO crear(ConsumoAguaRequestDTO r);
    ConsumoAguaResponseDTO actualizar(Long id, ConsumoAguaRequestDTO r);
    void eliminar(Long id);
}
