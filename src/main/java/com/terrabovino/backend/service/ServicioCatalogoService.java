package com.terrabovino.backend.service;
import java.util.List;

import com.terrabovino.backend.dto.request.ServicioCatalogoRequestDTO;
import com.terrabovino.backend.dto.response.ServicioCatalogoResponseDTO;
public interface ServicioCatalogoService {
List<ServicioCatalogoResponseDTO> listar();
ServicioCatalogoResponseDTO guardar(ServicioCatalogoRequestDTO r);
void eliminar(Long id);
ServicioCatalogoResponseDTO actualizar(Long id,ServicioCatalogoRequestDTO r);
}
