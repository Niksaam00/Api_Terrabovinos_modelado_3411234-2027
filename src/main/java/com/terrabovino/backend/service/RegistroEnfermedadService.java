package com.terrabovino.backend.service;

import com.terrabovino.backend.dto.request.RegistroEnfermedadRequestDTO;
import com.terrabovino.backend.dto.response.RegistroEnfermedadResponseDTO;
import java.util.List;
public interface RegistroEnfermedadService {
    List<RegistroEnfermedadResponseDTO> obtenerTodos();
    RegistroEnfermedadResponseDTO obtenerPorId(Long id);
    RegistroEnfermedadResponseDTO crear(RegistroEnfermedadRequestDTO r);
    RegistroEnfermedadResponseDTO actualizar(Long id, RegistroEnfermedadRequestDTO r);
    void eliminar(Long id);
}
