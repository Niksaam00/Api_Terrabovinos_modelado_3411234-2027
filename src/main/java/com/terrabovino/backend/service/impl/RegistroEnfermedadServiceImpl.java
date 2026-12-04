package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.RegistroEnfermedadRequestDTO;
import com.terrabovino.backend.dto.response.RegistroEnfermedadResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Bovino;
import com.terrabovino.backend.model.RegistroEnfermedad;
import com.terrabovino.backend.model.Usuario;
import com.terrabovino.backend.repository.RegistroEnfermedadRepository;
import com.terrabovino.backend.service.RegistroEnfermedadService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class RegistroEnfermedadServiceImpl implements RegistroEnfermedadService {
    private final RegistroEnfermedadRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private RegistroEnfermedad buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<RegistroEnfermedadResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public RegistroEnfermedadResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public RegistroEnfermedadResponseDTO crear(RegistroEnfermedadRequestDTO r) { RegistroEnfermedad e = new RegistroEnfermedad(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public RegistroEnfermedadResponseDTO actualizar(Long id, RegistroEnfermedadRequestDTO r) { RegistroEnfermedad e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(RegistroEnfermedad e, RegistroEnfermedadRequestDTO r) {
        if (r.getBovinoId() != null && em.find(Bovino.class, r.getBovinoId()) == null) throw new ResourceNotFoundException("bovino_id no encontrado");
        if (r.getReportadoPorId() != null && em.find(Usuario.class, r.getReportadoPorId()) == null) throw new ResourceNotFoundException("reportado_por_id no encontrado");
        e.setBovino(r.getBovinoId() == null ? null : em.find(Bovino.class, r.getBovinoId()));
        e.setEnfermedadNombre(r.getEnfermedadNombre());
        e.setFechaDeteccion(r.getFechaDeteccion());
        e.setSeveridad(r.getSeveridad() == null ? "Moderada" : r.getSeveridad());
        e.setRequiereAislamiento(r.getRequiereAislamiento() == null ? false : r.getRequiereAislamiento());
        e.setSignosClinicos(r.getSignosClinicos());
        e.setReportadoPor(r.getReportadoPorId() == null ? null : em.find(Usuario.class, r.getReportadoPorId()));
    }
    private RegistroEnfermedadResponseDTO convertir(RegistroEnfermedad e) {
        RegistroEnfermedadResponseDTO out = new RegistroEnfermedadResponseDTO();
        out.setId(e.getId());
        out.setCreatedAt(e.getCreatedAt());
        out.setBovinoId(e.getBovino() == null ? null : e.getBovino().getId());
        out.setEnfermedadNombre(e.getEnfermedadNombre());
        out.setFechaDeteccion(e.getFechaDeteccion());
        out.setSeveridad(e.getSeveridad());
        out.setRequiereAislamiento(e.getRequiereAislamiento());
        out.setSignosClinicos(e.getSignosClinicos());
        out.setReportadoPorId(e.getReportadoPor() == null ? null : e.getReportadoPor().getId());
        return out;
    }
}
