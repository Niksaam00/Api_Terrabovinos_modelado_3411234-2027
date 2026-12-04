package com.terrabovino.backend.service;

import com.terrabovino.backend.dto.request.ControlVeterinarioRequestDTO;
import com.terrabovino.backend.dto.response.ControlVeterinarioResponseDTO;
import java.util.List;
public interface ControlVeterinarioService {
    List<ControlVeterinarioResponseDTO> obtenerTodos();
    ControlVeterinarioResponseDTO obtenerPorId(Long id);
    ControlVeterinarioResponseDTO crear(ControlVeterinarioRequestDTO r);
    ControlVeterinarioResponseDTO actualizar(Long id, ControlVeterinarioRequestDTO r);
    void eliminar(Long id);
}
