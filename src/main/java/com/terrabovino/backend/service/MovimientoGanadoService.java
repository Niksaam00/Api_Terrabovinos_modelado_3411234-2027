package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.MovimientoGanadoRequestDTO;
import com.terrabovino.backend.dto.response.MovimientoGanadoResponseDTO;
public interface MovimientoGanadoService {
    List<MovimientoGanadoResponseDTO> obtenerTodos();
    MovimientoGanadoResponseDTO obtenerPorId(Long id);
    MovimientoGanadoResponseDTO crear(MovimientoGanadoRequestDTO r);
    MovimientoGanadoResponseDTO actualizar(Long id, MovimientoGanadoRequestDTO r);
    void eliminar(Long id);
}
