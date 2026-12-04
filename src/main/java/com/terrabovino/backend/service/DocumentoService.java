package com.terrabovino.backend.service;
import java.util.List;

import com.terrabovino.backend.dto.request.DocumentoRequestDTO;
import com.terrabovino.backend.dto.response.DocumentoResponseDTO;
public interface DocumentoService {
List<DocumentoResponseDTO> listar();
DocumentoResponseDTO guardar(DocumentoRequestDTO r);
void eliminar(Long id);
DocumentoResponseDTO actualizar(Long id,DocumentoRequestDTO r);
}
