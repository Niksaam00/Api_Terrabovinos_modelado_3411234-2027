package com.terrabovino.backend.service;

import com.terrabovino.backend.dto.request.RegistroGastoRequestDTO;
import com.terrabovino.backend.dto.response.RegistroGastoResponseDTO;
import java.util.List;
public interface RegistroGastoService {
    List<RegistroGastoResponseDTO> obtenerTodos();
    RegistroGastoResponseDTO obtenerPorId(Long id);
    RegistroGastoResponseDTO crear(RegistroGastoRequestDTO r);
    RegistroGastoResponseDTO actualizar(Long id, RegistroGastoRequestDTO r);
    void eliminar(Long id);
}
