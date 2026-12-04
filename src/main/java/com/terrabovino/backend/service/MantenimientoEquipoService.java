package com.terrabovino.backend.service;
import java.util.List;

import com.terrabovino.backend.dto.request.MantenimientoEquipoRequestDTO;
import com.terrabovino.backend.dto.response.MantenimientoEquipoResponseDTO;
public interface MantenimientoEquipoService {
List<MantenimientoEquipoResponseDTO> listar();
MantenimientoEquipoResponseDTO guardar(MantenimientoEquipoRequestDTO r);
void eliminar(Long id);
MantenimientoEquipoResponseDTO actualizar(Long id,MantenimientoEquipoRequestDTO r);
}
