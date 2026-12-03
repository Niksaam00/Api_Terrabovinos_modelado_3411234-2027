package com.terrabovino.backend.service;

import com.terrabovino.backend.dto.request.MovimientoGanadoRequestDTO;
import com.terrabovino.backend.dto.response.MovimientoGanadoResponseDTO;
import java.util.List;
public interface MovimientoGanadoService {
    List<MovimientoGanadoResponseDTO> obtenerTodos();
    MovimientoGanadoResponseDTO obtenerPorId(Long id);
    MovimientoGanadoResponseDTO crear(MovimientoGanadoRequestDTO r);
    MovimientoGanadoResponseDTO actualizar(Long id, MovimientoGanadoRequestDTO r);
    void eliminar(Long id);
}
