package com.terrabovino.backend.service;

import com.terrabovino.backend.dto.request.ConsumoAguaRequestDTO;
import com.terrabovino.backend.dto.response.ConsumoAguaResponseDTO;
import java.util.List;
public interface ConsumoAguaService {
    List<ConsumoAguaResponseDTO> obtenerTodos();
    ConsumoAguaResponseDTO obtenerPorId(Long id);
    ConsumoAguaResponseDTO crear(ConsumoAguaRequestDTO r);
    ConsumoAguaResponseDTO actualizar(Long id, ConsumoAguaRequestDTO r);
    void eliminar(Long id);
}
