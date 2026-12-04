package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.RegistroEnfermedadRequestDTO;
import com.terrabovino.backend.dto.response.RegistroEnfermedadResponseDTO;
public interface RegistroEnfermedadService {
    List<RegistroEnfermedadResponseDTO> obtenerTodos();
    RegistroEnfermedadResponseDTO obtenerPorId(Long id);
    RegistroEnfermedadResponseDTO crear(RegistroEnfermedadRequestDTO r);
    RegistroEnfermedadResponseDTO actualizar(Long id, RegistroEnfermedadRequestDTO r);
    void eliminar(Long id);
}
