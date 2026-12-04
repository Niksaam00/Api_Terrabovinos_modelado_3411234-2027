package com.terrabovino.backend.service;
import java.util.List;

import com.terrabovino.backend.dto.request.PesajeRequestDTO;
import com.terrabovino.backend.dto.response.PesajeResponseDTO;
public interface PesajeService {
 List<PesajeResponseDTO> listar();
 PesajeResponseDTO guardar(Long id, PesajeRequestDTO r, Long usuario);
 void eliminar(Long id);
}
