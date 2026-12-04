package com.terrabovino.backend.service;

import java.util.List;

import com.terrabovino.backend.dto.request.ClienteRequestDTO;
import com.terrabovino.backend.dto.response.ClienteResponseDTO;
public interface ClienteService {
    List<ClienteResponseDTO> obtenerTodos();
    ClienteResponseDTO obtenerPorId(Long id);
    ClienteResponseDTO crear(ClienteRequestDTO r);
    ClienteResponseDTO actualizar(Long id, ClienteRequestDTO r);
    void eliminar(Long id);
}
