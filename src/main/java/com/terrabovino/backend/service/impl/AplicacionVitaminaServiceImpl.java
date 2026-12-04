package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.AplicacionVitaminaRequestDTO;
import com.terrabovino.backend.dto.response.AplicacionVitaminaResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.AplicacionVitamina;
import com.terrabovino.backend.model.Bovino;
import com.terrabovino.backend.model.Usuario;
import com.terrabovino.backend.repository.AplicacionVitaminaRepository;
import com.terrabovino.backend.service.AplicacionVitaminaService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class AplicacionVitaminaServiceImpl implements AplicacionVitaminaService {
    private final AplicacionVitaminaRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private AplicacionVitamina buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<AplicacionVitaminaResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public AplicacionVitaminaResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public AplicacionVitaminaResponseDTO crear(AplicacionVitaminaRequestDTO r) { AplicacionVitamina e = new AplicacionVitamina(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public AplicacionVitaminaResponseDTO actualizar(Long id, AplicacionVitaminaRequestDTO r) { AplicacionVitamina e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(AplicacionVitamina e, AplicacionVitaminaRequestDTO r) {
        if (r.getBovinoId() != null && em.find(Bovino.class, r.getBovinoId()) == null) throw new ResourceNotFoundException("bovino_id no encontrado");
        if (r.getResponsableId() != null && em.find(Usuario.class, r.getResponsableId()) == null) throw new ResourceNotFoundException("responsable_id no encontrado");
        e.setBovino(r.getBovinoId() == null ? null : em.find(Bovino.class, r.getBovinoId()));
        e.setProductoVitamina(r.getProductoVitamina());
        e.setDosisMl(r.getDosisMl());
        e.setFechaAplicacion(r.getFechaAplicacion());
        e.setResponsable(r.getResponsableId() == null ? null : em.find(Usuario.class, r.getResponsableId()));
    }
    private AplicacionVitaminaResponseDTO convertir(AplicacionVitamina e) {
        AplicacionVitaminaResponseDTO out = new AplicacionVitaminaResponseDTO();
        out.setId(e.getId());
        out.setCreatedAt(e.getCreatedAt());
        out.setBovinoId(e.getBovino() == null ? null : e.getBovino().getId());
        out.setProductoVitamina(e.getProductoVitamina());
        out.setDosisMl(e.getDosisMl());
        out.setFechaAplicacion(e.getFechaAplicacion());
        out.setResponsableId(e.getResponsable() == null ? null : e.getResponsable().getId());
        return out;
    }
}
