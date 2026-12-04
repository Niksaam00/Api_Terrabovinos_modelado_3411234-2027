package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.AnalisisLaboratorioRequestDTO;
import com.terrabovino.backend.dto.response.AnalisisLaboratorioResponseDTO;
public interface AnalisisLaboratorioService {
    List<AnalisisLaboratorioResponseDTO> obtenerTodos();
    AnalisisLaboratorioResponseDTO obtenerPorId(Long id);
    AnalisisLaboratorioResponseDTO crear(AnalisisLaboratorioRequestDTO r);
    AnalisisLaboratorioResponseDTO actualizar(Long id, AnalisisLaboratorioRequestDTO r);
    void eliminar(Long id);
}
