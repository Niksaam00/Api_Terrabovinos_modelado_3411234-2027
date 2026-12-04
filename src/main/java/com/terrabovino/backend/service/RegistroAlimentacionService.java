package com.terrabovino.backend.service;

import com.terrabovino.backend.dto.request.RegistroAlimentacionRequestDTO;
import com.terrabovino.backend.dto.response.RegistroAlimentacionResponseDTO;
import java.util.List;
public interface RegistroAlimentacionService {
    List<RegistroAlimentacionResponseDTO> obtenerTodos();
    RegistroAlimentacionResponseDTO obtenerPorId(Long id);
    RegistroAlimentacionResponseDTO crear(RegistroAlimentacionRequestDTO r);
    RegistroAlimentacionResponseDTO actualizar(Long id, RegistroAlimentacionRequestDTO r);
    void eliminar(Long id);
}
