package com.terrabovino.backend.service;
import java.util.List;

import com.terrabovino.backend.dto.request.PermisoRequestDTO;
import com.terrabovino.backend.dto.response.PermisoResponseDTO;
public interface PermisoService {
List<PermisoResponseDTO> listar();
PermisoResponseDTO guardar(PermisoRequestDTO r);
void eliminar(Long id);
PermisoResponseDTO actualizar(Long id,PermisoRequestDTO r);
}
