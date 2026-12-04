package com.terrabovino.backend.service;

import com.terrabovino.backend.dto.request.ClienteRequestDTO;
import com.terrabovino.backend.dto.response.ClienteResponseDTO;
import java.util.List;
public interface ClienteService {
    List<ClienteResponseDTO> obtenerTodos();
    ClienteResponseDTO obtenerPorId(Long id);
    ClienteResponseDTO crear(ClienteRequestDTO r);
    ClienteResponseDTO actualizar(Long id, ClienteRequestDTO r);
    void eliminar(Long id);
}
