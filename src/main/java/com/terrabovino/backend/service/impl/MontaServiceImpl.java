package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.MontaRequestDTO;
import com.terrabovino.backend.dto.response.MontaResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Bovino;
import com.terrabovino.backend.model.Monta;
import com.terrabovino.backend.model.Usuario;
import com.terrabovino.backend.repository.MontaRepository;
import com.terrabovino.backend.service.MontaService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class MontaServiceImpl implements MontaService {
    private final MontaRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private Monta buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<MontaResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public MontaResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public MontaResponseDTO crear(MontaRequestDTO r) { Monta e = new Monta(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public MontaResponseDTO actualizar(Long id, MontaRequestDTO r) { Monta e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(Monta e, MontaRequestDTO r) {
        if (r.getHembraId() != null && em.find(Bovino.class, r.getHembraId()) == null) throw new ResourceNotFoundException("hembra_id no encontrado");
        e.setHembra(r.getHembraId() == null ? null : em.find(Bovino.class, r.getHembraId()));
        if (r.getToroId() != null && em.find(Bovino.class, r.getToroId()) == null) throw new ResourceNotFoundException("toro_id no encontrado");
        e.setToro(r.getToroId() == null ? null : em.find(Bovino.class, r.getToroId()));
        e.setFechaMonta(r.getFechaMonta());
        e.setTipoMonta(r.getTipoMonta() == null ? "Controlada" : r.getTipoMonta());
        if (r.getResponsableId() != null && em.find(Usuario.class, r.getResponsableId()) == null) throw new ResourceNotFoundException("responsable_id no encontrado");
        e.setResponsable(r.getResponsableId() == null ? null : em.find(Usuario.class, r.getResponsableId()));
        e.setObservaciones(r.getObservaciones());
    }
    private MontaResponseDTO convertir(Monta e) {
        MontaResponseDTO out = new MontaResponseDTO();
        out.setId(e.getId());
        out.setHembraId(e.getHembra() == null ? null : e.getHembra().getId());
        out.setToroId(e.getToro() == null ? null : e.getToro().getId());
        out.setFechaMonta(e.getFechaMonta());
        out.setTipoMonta(e.getTipoMonta());
        out.setResponsableId(e.getResponsable() == null ? null : e.getResponsable().getId());
        out.setObservaciones(e.getObservaciones());
        out.setCreatedAt(e.getCreatedAt());
        return out;
    }
}
