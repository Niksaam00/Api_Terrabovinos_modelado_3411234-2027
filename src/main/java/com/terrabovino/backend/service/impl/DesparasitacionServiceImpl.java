package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.DesparasitacionRequestDTO;
import com.terrabovino.backend.dto.response.DesparasitacionResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Bovino;
import com.terrabovino.backend.model.Desparasitacion;
import com.terrabovino.backend.model.Usuario;
import com.terrabovino.backend.repository.DesparasitacionRepository;
import com.terrabovino.backend.service.DesparasitacionService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class DesparasitacionServiceImpl implements DesparasitacionService {
    private final DesparasitacionRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private Desparasitacion buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<DesparasitacionResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public DesparasitacionResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public DesparasitacionResponseDTO crear(DesparasitacionRequestDTO r) { Desparasitacion e = new Desparasitacion(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public DesparasitacionResponseDTO actualizar(Long id, DesparasitacionRequestDTO r) { Desparasitacion e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(Desparasitacion e, DesparasitacionRequestDTO r) {
        if (r.getBovinoId() != null && em.find(Bovino.class, r.getBovinoId()) == null) throw new ResourceNotFoundException("bovino_id no encontrado");
        if (r.getResponsableId() != null && em.find(Usuario.class, r.getResponsableId()) == null) throw new ResourceNotFoundException("responsable_id no encontrado");
        e.setBovino(r.getBovinoId() == null ? null : em.find(Bovino.class, r.getBovinoId()));
        e.setProducto(r.getProducto());
        e.setDosisMl(r.getDosisMl());
        e.setViaAdministracion(r.getViaAdministracion());
        e.setFechaAplicacion(r.getFechaAplicacion());
        e.setProximaFecha(r.getProximaFecha());
        e.setResponsable(r.getResponsableId() == null ? null : em.find(Usuario.class, r.getResponsableId()));
    }
    private DesparasitacionResponseDTO convertir(Desparasitacion e) {
        DesparasitacionResponseDTO out = new DesparasitacionResponseDTO();
        out.setId(e.getId());
        out.setCreatedAt(e.getCreatedAt());
        out.setBovinoId(e.getBovino() == null ? null : e.getBovino().getId());
        out.setProducto(e.getProducto());
        out.setDosisMl(e.getDosisMl());
        out.setViaAdministracion(e.getViaAdministracion());
        out.setFechaAplicacion(e.getFechaAplicacion());
        out.setProximaFecha(e.getProximaFecha());
        out.setResponsableId(e.getResponsable() == null ? null : e.getResponsable().getId());
        return out;
    }
}
