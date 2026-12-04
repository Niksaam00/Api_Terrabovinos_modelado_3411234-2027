package com.terrabovino.backend.service;

import com.terrabovino.backend.dto.request.VentaGanadoRequestDTO;
import com.terrabovino.backend.dto.response.VentaGanadoResponseDTO;
import java.util.List;
public interface VentaGanadoService {
    List<VentaGanadoResponseDTO> obtenerTodos();
    VentaGanadoResponseDTO obtenerPorId(Long id);
    VentaGanadoResponseDTO crear(VentaGanadoRequestDTO r);
    VentaGanadoResponseDTO actualizar(Long id, VentaGanadoRequestDTO r);
    void eliminar(Long id);
}
