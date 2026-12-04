package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.TratamientoMedicoRequestDTO;
import com.terrabovino.backend.dto.response.TratamientoMedicoResponseDTO;
public interface TratamientoMedicoService {
    List<TratamientoMedicoResponseDTO> obtenerTodos();
    TratamientoMedicoResponseDTO obtenerPorId(Long id);
    TratamientoMedicoResponseDTO crear(TratamientoMedicoRequestDTO r);
    TratamientoMedicoResponseDTO actualizar(Long id, TratamientoMedicoRequestDTO r);
    void eliminar(Long id);
}
