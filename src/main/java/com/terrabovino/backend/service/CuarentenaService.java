package com.terrabovino.backend.service;

import com.terrabovino.backend.dto.request.CuarentenaRequestDTO;
import com.terrabovino.backend.dto.response.CuarentenaResponseDTO;
import java.util.List;
public interface CuarentenaService {
    List<CuarentenaResponseDTO> obtenerTodos();
    CuarentenaResponseDTO obtenerPorId(Long id);
    CuarentenaResponseDTO crear(CuarentenaRequestDTO r);
    CuarentenaResponseDTO actualizar(Long id, CuarentenaRequestDTO r);
    void eliminar(Long id);
}
