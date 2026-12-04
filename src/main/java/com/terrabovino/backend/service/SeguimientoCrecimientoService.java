package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.SeguimientoCrecimientoRequestDTO;
import com.terrabovino.backend.dto.response.SeguimientoCrecimientoResponseDTO;
public interface SeguimientoCrecimientoService {
    List<SeguimientoCrecimientoResponseDTO> obtenerTodos();
    SeguimientoCrecimientoResponseDTO obtenerPorId(Long id);
    SeguimientoCrecimientoResponseDTO crear(SeguimientoCrecimientoRequestDTO r);
    SeguimientoCrecimientoResponseDTO actualizar(Long id, SeguimientoCrecimientoRequestDTO r);
    void eliminar(Long id);
}
