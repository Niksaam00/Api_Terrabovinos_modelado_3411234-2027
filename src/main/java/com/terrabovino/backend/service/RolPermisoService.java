package com.terrabovino.backend.service;
import java.util.List;

import com.terrabovino.backend.dto.request.RolPermisoRequestDTO;
import com.terrabovino.backend.dto.response.RolPermisoResponseDTO;
import com.terrabovino.backend.model.RolPermisoId;
public interface RolPermisoService {
List<RolPermisoResponseDTO> listar();
RolPermisoResponseDTO guardar(RolPermisoRequestDTO r);
void eliminar(RolPermisoId id);
}
