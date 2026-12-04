package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.ProduccionLecheRequestDTO;
import com.terrabovino.backend.dto.response.ProduccionLecheResponseDTO;

public interface ProduccionLecheService {
    List<ProduccionLecheResponseDTO> obtenerTodas();
    List<ProduccionLecheResponseDTO> obtenerPorBovino(Long bovinoId);
    ProduccionLecheResponseDTO registrarProduccion(ProduccionLecheRequestDTO request);
}
