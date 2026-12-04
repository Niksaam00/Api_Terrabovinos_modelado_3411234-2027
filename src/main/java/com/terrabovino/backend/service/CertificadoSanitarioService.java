package com.terrabovino.backend.service;

import com.terrabovino.backend.dto.request.CertificadoSanitarioRequestDTO;
import com.terrabovino.backend.dto.response.CertificadoSanitarioResponseDTO;
import java.util.List;
public interface CertificadoSanitarioService {
    List<CertificadoSanitarioResponseDTO> obtenerTodos();
    CertificadoSanitarioResponseDTO obtenerPorId(Long id);
    CertificadoSanitarioResponseDTO crear(CertificadoSanitarioRequestDTO r);
    CertificadoSanitarioResponseDTO actualizar(Long id, CertificadoSanitarioRequestDTO r);
    void eliminar(Long id);
}
