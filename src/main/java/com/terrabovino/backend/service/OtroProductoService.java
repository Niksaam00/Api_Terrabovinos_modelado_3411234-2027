package com.terrabovino.backend.service;
import java.util.List;

import com.terrabovino.backend.dto.request.OtroProductoRequestDTO;
import com.terrabovino.backend.dto.response.OtroProductoResponseDTO;
public interface OtroProductoService {
List<OtroProductoResponseDTO> listar();
OtroProductoResponseDTO guardar(OtroProductoRequestDTO r);
void eliminar(Long id);
OtroProductoResponseDTO actualizar(Long id,OtroProductoRequestDTO r);
}
