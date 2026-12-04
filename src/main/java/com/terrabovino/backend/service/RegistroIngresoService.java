package com.terrabovino.backend.service;

import com.terrabovino.backend.dto.request.RegistroIngresoRequestDTO;
import com.terrabovino.backend.dto.response.RegistroIngresoResponseDTO;
import java.util.List;
public interface RegistroIngresoService {
    List<RegistroIngresoResponseDTO> obtenerTodos();
    RegistroIngresoResponseDTO obtenerPorId(Long id);
    RegistroIngresoResponseDTO crear(RegistroIngresoRequestDTO r);
    RegistroIngresoResponseDTO actualizar(Long id, RegistroIngresoRequestDTO r);
    void eliminar(Long id);
}
