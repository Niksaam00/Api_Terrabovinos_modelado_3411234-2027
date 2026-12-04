package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.MontaRequestDTO;
import com.terrabovino.backend.dto.response.MontaResponseDTO;
public interface MontaService {
    List<MontaResponseDTO> obtenerTodos();
    MontaResponseDTO obtenerPorId(Long id);
    MontaResponseDTO crear(MontaRequestDTO r);
    MontaResponseDTO actualizar(Long id, MontaRequestDTO r);
    void eliminar(Long id);
}
