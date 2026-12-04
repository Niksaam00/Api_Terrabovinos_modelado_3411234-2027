package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.NacimientoRequestDTO;
import com.terrabovino.backend.dto.response.NacimientoResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Bovino;
import com.terrabovino.backend.model.Nacimiento;
import com.terrabovino.backend.model.Parto;
import com.terrabovino.backend.repository.NacimientoRepository;
import com.terrabovino.backend.service.NacimientoService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class NacimientoServiceImpl implements NacimientoService {
    private final NacimientoRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private Nacimiento buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<NacimientoResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public NacimientoResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public NacimientoResponseDTO crear(NacimientoRequestDTO r) { Nacimiento e = new Nacimiento(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public NacimientoResponseDTO actualizar(Long id, NacimientoRequestDTO r) { Nacimiento e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(Nacimiento e, NacimientoRequestDTO r) {
        if (r.getPartoId() != null && em.find(Parto.class, r.getPartoId()) == null) throw new ResourceNotFoundException("parto_id no encontrado");
        e.setParto(r.getPartoId() == null ? null : em.find(Parto.class, r.getPartoId()));
        if (r.getCriaBovinoId() != null && em.find(Bovino.class, r.getCriaBovinoId()) == null) throw new ResourceNotFoundException("cria_bovino_id no encontrado");
        e.setCriaBovino(r.getCriaBovinoId() == null ? null : em.find(Bovino.class, r.getCriaBovinoId()));
        e.setSexoCria(r.getSexoCria());
        e.setPesoNacimientoKg(r.getPesoNacimientoKg());
        e.setVigorCria(r.getVigorCria() == null ? "Vigoroso" : r.getVigorCria());
        e.setEstadoCria(r.getEstadoCria() == null ? "Viviendo" : r.getEstadoCria());
    }
    private NacimientoResponseDTO convertir(Nacimiento e) {
        NacimientoResponseDTO out = new NacimientoResponseDTO();
        out.setId(e.getId());
        out.setPartoId(e.getParto() == null ? null : e.getParto().getId());
        out.setCriaBovinoId(e.getCriaBovino() == null ? null : e.getCriaBovino().getId());
        out.setSexoCria(e.getSexoCria());
        out.setPesoNacimientoKg(e.getPesoNacimientoKg());
        out.setVigorCria(e.getVigorCria());
        out.setEstadoCria(e.getEstadoCria());
        out.setCreatedAt(e.getCreatedAt());
        return out;
    }
}
