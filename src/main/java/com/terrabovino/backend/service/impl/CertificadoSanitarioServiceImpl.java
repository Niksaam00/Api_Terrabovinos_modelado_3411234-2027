package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.CertificadoSanitarioRequestDTO;
import com.terrabovino.backend.dto.response.CertificadoSanitarioResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Bovino;
import com.terrabovino.backend.model.CertificadoSanitario;
import com.terrabovino.backend.repository.CertificadoSanitarioRepository;
import com.terrabovino.backend.service.CertificadoSanitarioService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class CertificadoSanitarioServiceImpl implements CertificadoSanitarioService {
    private final CertificadoSanitarioRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private CertificadoSanitario buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<CertificadoSanitarioResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public CertificadoSanitarioResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public CertificadoSanitarioResponseDTO crear(CertificadoSanitarioRequestDTO r) { CertificadoSanitario e = new CertificadoSanitario(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public CertificadoSanitarioResponseDTO actualizar(Long id, CertificadoSanitarioRequestDTO r) { CertificadoSanitario e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(CertificadoSanitario e, CertificadoSanitarioRequestDTO r) {
        if (r.getBovinoId() != null && em.find(Bovino.class, r.getBovinoId()) == null) throw new ResourceNotFoundException("bovino_id no encontrado");
        e.setBovino(r.getBovinoId() == null ? null : em.find(Bovino.class, r.getBovinoId()));
        e.setNumeroCertificado(r.getNumeroCertificado());
        e.setEntidadEmisora(r.getEntidadEmisora() == null ? "ICA" : r.getEntidadEmisora());
        e.setFechaEmision(r.getFechaEmision());
        e.setFechaVencimiento(r.getFechaVencimiento());
        e.setFinalidad(r.getFinalidad());
    }
    private CertificadoSanitarioResponseDTO convertir(CertificadoSanitario e) {
        CertificadoSanitarioResponseDTO out = new CertificadoSanitarioResponseDTO();
        out.setId(e.getId());
        out.setBovinoId(e.getBovino() == null ? null : e.getBovino().getId());
        out.setNumeroCertificado(e.getNumeroCertificado());
        out.setEntidadEmisora(e.getEntidadEmisora());
        out.setFechaEmision(e.getFechaEmision());
        out.setFechaVencimiento(e.getFechaVencimiento());
        out.setFinalidad(e.getFinalidad());
        out.setCreatedAt(e.getCreatedAt());
        return out;
    }
}
