package com.terrabovino.backend.service;
import java.util.List;

import com.terrabovino.backend.dto.request.CostoVeterinarioRequestDTO;
import com.terrabovino.backend.dto.response.CostoVeterinarioResponseDTO;
public interface CostoVeterinarioService {
List<CostoVeterinarioResponseDTO> listar();
CostoVeterinarioResponseDTO guardar(CostoVeterinarioRequestDTO r);
void eliminar(Long id);
CostoVeterinarioResponseDTO actualizar(Long id,CostoVeterinarioRequestDTO r);
}
