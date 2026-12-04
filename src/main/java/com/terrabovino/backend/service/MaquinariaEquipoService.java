package com.terrabovino.backend.service;
import java.util.List;

import com.terrabovino.backend.dto.request.MaquinariaEquipoRequestDTO;
import com.terrabovino.backend.dto.response.MaquinariaEquipoResponseDTO;
public interface MaquinariaEquipoService {
List<MaquinariaEquipoResponseDTO> listar();
MaquinariaEquipoResponseDTO guardar(MaquinariaEquipoRequestDTO r);
void eliminar(Long id);
MaquinariaEquipoResponseDTO actualizar(Long id,MaquinariaEquipoRequestDTO r);
}
