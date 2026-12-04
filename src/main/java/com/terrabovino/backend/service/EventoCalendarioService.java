package com.terrabovino.backend.service;
import java.util.List;

import com.terrabovino.backend.dto.request.EventoCalendarioRequestDTO;
import com.terrabovino.backend.dto.response.EventoCalendarioResponseDTO;
public interface EventoCalendarioService {
List<EventoCalendarioResponseDTO> listar();
EventoCalendarioResponseDTO guardar(EventoCalendarioRequestDTO r);
void eliminar(Long id);
EventoCalendarioResponseDTO actualizar(Long id,EventoCalendarioRequestDTO r);
}
