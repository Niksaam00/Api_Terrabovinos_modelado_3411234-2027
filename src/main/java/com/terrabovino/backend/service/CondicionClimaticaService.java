package com.terrabovino.backend.service;
import java.util.List;

import com.terrabovino.backend.dto.request.CondicionClimaticaRequestDTO;
import com.terrabovino.backend.dto.response.CondicionClimaticaResponseDTO;
public interface CondicionClimaticaService {
List<CondicionClimaticaResponseDTO> listar();
CondicionClimaticaResponseDTO guardar(CondicionClimaticaRequestDTO r);
void eliminar(Long id);
CondicionClimaticaResponseDTO actualizar(Long id,CondicionClimaticaRequestDTO r);
}
