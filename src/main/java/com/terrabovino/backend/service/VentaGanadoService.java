package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.VentaGanadoRequestDTO;
import com.terrabovino.backend.dto.response.VentaGanadoResponseDTO;
public interface VentaGanadoService {
    List<VentaGanadoResponseDTO> obtenerTodos();
    VentaGanadoResponseDTO obtenerPorId(Long id);
    VentaGanadoResponseDTO crear(VentaGanadoRequestDTO r);
    VentaGanadoResponseDTO actualizar(Long id, VentaGanadoRequestDTO r);
    void eliminar(Long id);
}
