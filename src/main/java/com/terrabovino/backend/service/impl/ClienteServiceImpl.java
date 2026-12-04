package com.terrabovino.backend.service.impl;

import com.terrabovino.backend.dto.request.ClienteRequestDTO;
import com.terrabovino.backend.dto.response.ClienteResponseDTO;
import java.util.List;
import com.terrabovino.backend.model.*;
import com.terrabovino.backend.repository.ClienteRepository;
import com.terrabovino.backend.service.ClienteService;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import jakarta.persistence.EntityManager;
import org.springframework.jdbc.core.JdbcTemplate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.*;
@Service @RequiredArgsConstructor @Transactional
public class ClienteServiceImpl implements ClienteService {
    private final ClienteRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private Cliente buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<ClienteResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public ClienteResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public ClienteResponseDTO crear(ClienteRequestDTO r) { Cliente e = new Cliente(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public ClienteResponseDTO actualizar(Long id, ClienteRequestDTO r) { Cliente e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(Cliente e, ClienteRequestDTO r) {
        e.setNombreRazonSocial(r.getNombreRazonSocial());
        e.setNitCedula(r.getNitCedula());
        e.setTelefono(r.getTelefono());
        e.setCorreo(r.getCorreo());
        e.setDireccion(r.getDireccion());
        e.setMunicipio(r.getMunicipio());
        e.setTipoCliente(r.getTipoCliente());
    }
    private ClienteResponseDTO convertir(Cliente e) {
        ClienteResponseDTO out = new ClienteResponseDTO();
        out.setId(e.getId());
        out.setNombreRazonSocial(e.getNombreRazonSocial());
        out.setNitCedula(e.getNitCedula());
        out.setTelefono(e.getTelefono());
        out.setCorreo(e.getCorreo());
        out.setDireccion(e.getDireccion());
        out.setMunicipio(e.getMunicipio());
        out.setTipoCliente(e.getTipoCliente());
        out.setCreatedAt(e.getCreatedAt());
        return out;
    }
}
