package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.CertificadoSanitarioRequestDTO;
import com.terrabovino.backend.dto.response.CertificadoSanitarioResponseDTO;
public interface CertificadoSanitarioService {
    List<CertificadoSanitarioResponseDTO> obtenerTodos();
    CertificadoSanitarioResponseDTO obtenerPorId(Long id);
    CertificadoSanitarioResponseDTO crear(CertificadoSanitarioRequestDTO r);
    CertificadoSanitarioResponseDTO actualizar(Long id, CertificadoSanitarioRequestDTO r);
    void eliminar(Long id);
}
