package com.terrabovino.backend.service.impl;

import com.terrabovino.backend.dto.request.ProveedorRequestDTO;
import com.terrabovino.backend.dto.response.ProveedorResponseDTO;
import java.util.List;
import com.terrabovino.backend.model.*;
import com.terrabovino.backend.repository.ProveedorRepository;
import com.terrabovino.backend.service.ProveedorService;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import jakarta.persistence.EntityManager;
import org.springframework.jdbc.core.JdbcTemplate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.*;
@Service @RequiredArgsConstructor @Transactional
public class ProveedorServiceImpl implements ProveedorService {
    private final ProveedorRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private Proveedor buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<ProveedorResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public ProveedorResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public ProveedorResponseDTO crear(ProveedorRequestDTO r) { Proveedor e = new Proveedor(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public ProveedorResponseDTO actualizar(Long id, ProveedorRequestDTO r) { Proveedor e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(Proveedor e, ProveedorRequestDTO r) {
        e.setNombreEmpresa(r.getNombreEmpresa());
        e.setNitCedula(r.getNitCedula());
        e.setContactoPrincipal(r.getContactoPrincipal());
        e.setTelefono(r.getTelefono());
        e.setCorreo(r.getCorreo());
        e.setDireccion(r.getDireccion());
        e.setTipoInsumosServicios(r.getTipoInsumosServicios());
    }
    private ProveedorResponseDTO convertir(Proveedor e) {
        ProveedorResponseDTO out = new ProveedorResponseDTO();
        out.setId(e.getId());
        out.setNombreEmpresa(e.getNombreEmpresa());
        out.setNitCedula(e.getNitCedula());
        out.setContactoPrincipal(e.getContactoPrincipal());
        out.setTelefono(e.getTelefono());
        out.setCorreo(e.getCorreo());
        out.setDireccion(e.getDireccion());
        out.setTipoInsumosServicios(e.getTipoInsumosServicios());
        out.setCreatedAt(e.getCreatedAt());
        return out;
    }
}
