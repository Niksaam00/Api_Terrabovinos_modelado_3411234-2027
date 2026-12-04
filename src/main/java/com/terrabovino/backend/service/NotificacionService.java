package com.terrabovino.backend.service;
import java.util.List;

import com.terrabovino.backend.dto.request.NotificacionRequestDTO;
import com.terrabovino.backend.dto.response.NotificacionResponseDTO;
public interface NotificacionService {
List<NotificacionResponseDTO> listar();
NotificacionResponseDTO guardar(NotificacionRequestDTO r);
void eliminar(Long id);
NotificacionResponseDTO actualizar(Long id,NotificacionRequestDTO r);
}
