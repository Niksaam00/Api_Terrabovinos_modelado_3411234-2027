package com.terrabovino.backend.service;

import com.terrabovino.backend.dto.request.TratamientoMedicoRequestDTO;
import com.terrabovino.backend.dto.response.TratamientoMedicoResponseDTO;
import java.util.List;
public interface TratamientoMedicoService {
    List<TratamientoMedicoResponseDTO> obtenerTodos();
    TratamientoMedicoResponseDTO obtenerPorId(Long id);
    TratamientoMedicoResponseDTO crear(TratamientoMedicoRequestDTO r);
    TratamientoMedicoResponseDTO actualizar(Long id, TratamientoMedicoRequestDTO r);
    void eliminar(Long id);
}
