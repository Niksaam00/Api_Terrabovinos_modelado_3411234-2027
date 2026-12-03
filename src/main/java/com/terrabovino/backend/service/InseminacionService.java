package com.terrabovino.backend.service;

import com.terrabovino.backend.dto.request.InseminacionRequestDTO;
import com.terrabovino.backend.dto.response.InseminacionResponseDTO;
import java.util.List;
public interface InseminacionService {
    List<InseminacionResponseDTO> obtenerTodos();
    InseminacionResponseDTO obtenerPorId(Long id);
    InseminacionResponseDTO crear(InseminacionRequestDTO r);
    InseminacionResponseDTO actualizar(Long id, InseminacionRequestDTO r);
    void eliminar(Long id);
}
