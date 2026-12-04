package com.terrabovino.backend.service;
import java.util.List;

import com.terrabovino.backend.dto.request.SolicitudServicioRequestDTO;
import com.terrabovino.backend.dto.response.SolicitudServicioResponseDTO;
public interface SolicitudServicioService {
List<SolicitudServicioResponseDTO> listar();
SolicitudServicioResponseDTO guardar(SolicitudServicioRequestDTO r);
void eliminar(Long id);
SolicitudServicioResponseDTO actualizar(Long id,SolicitudServicioRequestDTO r);
}
