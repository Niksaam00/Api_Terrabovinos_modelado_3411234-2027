package com.terrabovino.backend.service;
import java.util.List;

import com.terrabovino.backend.dto.request.VentaProductoRequestDTO;
import com.terrabovino.backend.dto.response.VentaProductoResponseDTO;
public interface VentaProductoService {
List<VentaProductoResponseDTO> listar();
VentaProductoResponseDTO guardar(VentaProductoRequestDTO r);
void eliminar(Long id);
VentaProductoResponseDTO actualizar(Long id,VentaProductoRequestDTO r);
}
