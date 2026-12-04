package com.terrabovino.backend.service;

import com.terrabovino.backend.dto.request.SeguimientoCrecimientoRequestDTO;
import com.terrabovino.backend.dto.response.SeguimientoCrecimientoResponseDTO;
import java.util.List;
public interface SeguimientoCrecimientoService {
    List<SeguimientoCrecimientoResponseDTO> obtenerTodos();
    SeguimientoCrecimientoResponseDTO obtenerPorId(Long id);
    SeguimientoCrecimientoResponseDTO crear(SeguimientoCrecimientoRequestDTO r);
    SeguimientoCrecimientoResponseDTO actualizar(Long id, SeguimientoCrecimientoRequestDTO r);
    void eliminar(Long id);
}
