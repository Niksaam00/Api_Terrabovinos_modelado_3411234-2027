package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.ProduccionCarneRequestDTO;
import com.terrabovino.backend.dto.response.ProduccionCarneResponseDTO;
public interface ProduccionCarneService {
    List<ProduccionCarneResponseDTO> obtenerTodos();
    ProduccionCarneResponseDTO obtenerPorId(Long id);
    ProduccionCarneResponseDTO crear(ProduccionCarneRequestDTO r);
    ProduccionCarneResponseDTO actualizar(Long id, ProduccionCarneRequestDTO r);
    void eliminar(Long id);
}
