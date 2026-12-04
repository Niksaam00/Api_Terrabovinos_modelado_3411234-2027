package com.terrabovino.backend.service;
import java.util.List;

import com.terrabovino.backend.dto.request.ConfiguracionSistemaRequestDTO;
import com.terrabovino.backend.dto.response.ConfiguracionSistemaResponseDTO;
public interface ConfiguracionSistemaService {
List<ConfiguracionSistemaResponseDTO> listar();
ConfiguracionSistemaResponseDTO guardar(ConfiguracionSistemaRequestDTO r);
void eliminar(Long id);
ConfiguracionSistemaResponseDTO actualizar(Long id,ConfiguracionSistemaRequestDTO r);
}
