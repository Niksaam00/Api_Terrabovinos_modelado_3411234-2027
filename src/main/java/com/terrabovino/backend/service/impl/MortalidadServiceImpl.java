package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.MortalidadRequestDTO;
import com.terrabovino.backend.dto.response.MortalidadResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Bovino;
import com.terrabovino.backend.model.Mortalidad;
import com.terrabovino.backend.model.Usuario;
import com.terrabovino.backend.repository.MortalidadRepository;
import com.terrabovino.backend.service.MortalidadService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class MortalidadServiceImpl implements MortalidadService {
    private final MortalidadRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private Mortalidad buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<MortalidadResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public MortalidadResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public MortalidadResponseDTO crear(MortalidadRequestDTO r) { Mortalidad e = new Mortalidad(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public MortalidadResponseDTO actualizar(Long id, MortalidadRequestDTO r) { Mortalidad e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(Mortalidad e, MortalidadRequestDTO r) {
        if (r.getBovinoId() != null && em.find(Bovino.class, r.getBovinoId()) == null) throw new ResourceNotFoundException("bovino_id no encontrado");
        if (r.getResponsableId() != null && em.find(Usuario.class, r.getResponsableId()) == null) throw new ResourceNotFoundException("responsable_id no encontrado");
        e.setBovino(r.getBovinoId() == null ? null : em.find(Bovino.class, r.getBovinoId()));
        e.setFechaMuerte(r.getFechaMuerte());
        e.setCausaPrincipal(r.getCausaPrincipal());
        e.setDiagnosticoVeterinario(r.getDiagnosticoVeterinario());
        e.setActaDisposicionUrl(r.getActaDisposicionUrl());
        e.setResponsable(r.getResponsableId() == null ? null : em.find(Usuario.class, r.getResponsableId()));
        e.setObservaciones(r.getObservaciones());
    }
    private MortalidadResponseDTO convertir(Mortalidad e) {
        MortalidadResponseDTO out = new MortalidadResponseDTO();
        out.setId(e.getId());
        out.setCreatedAt(e.getCreatedAt());
        out.setBovinoId(e.getBovino() == null ? null : e.getBovino().getId());
        out.setFechaMuerte(e.getFechaMuerte());
        out.setCausaPrincipal(e.getCausaPrincipal());
        out.setDiagnosticoVeterinario(e.getDiagnosticoVeterinario());
        out.setActaDisposicionUrl(e.getActaDisposicionUrl());
        out.setResponsableId(e.getResponsable() == null ? null : e.getResponsable().getId());
        out.setObservaciones(e.getObservaciones());
        return out;
    }
}
