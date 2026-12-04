package com.terrabovino.backend.service;
import java.util.List;

import com.terrabovino.backend.dto.request.PrestamoReproductorRequestDTO;
import com.terrabovino.backend.dto.response.PrestamoReproductorResponseDTO;
public interface PrestamoReproductorService {
List<PrestamoReproductorResponseDTO> listar();
PrestamoReproductorResponseDTO guardar(PrestamoReproductorRequestDTO r);
void eliminar(Long id);
PrestamoReproductorResponseDTO actualizar(Long id,PrestamoReproductorRequestDTO r);
}
