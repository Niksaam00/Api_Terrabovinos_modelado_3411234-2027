package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.ProveedorRequestDTO;
import com.terrabovino.backend.dto.response.ProveedorResponseDTO;
public interface ProveedorService {
    List<ProveedorResponseDTO> obtenerTodos();
    ProveedorResponseDTO obtenerPorId(Long id);
    ProveedorResponseDTO crear(ProveedorRequestDTO r);
    ProveedorResponseDTO actualizar(Long id, ProveedorRequestDTO r);
    void eliminar(Long id);
}
