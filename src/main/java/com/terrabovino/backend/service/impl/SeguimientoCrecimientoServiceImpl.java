package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.SeguimientoCrecimientoRequestDTO;
import com.terrabovino.backend.dto.response.SeguimientoCrecimientoResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Bovino;
import com.terrabovino.backend.model.SeguimientoCrecimiento;
import com.terrabovino.backend.model.Usuario;
import com.terrabovino.backend.repository.SeguimientoCrecimientoRepository;
import com.terrabovino.backend.service.SeguimientoCrecimientoService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class SeguimientoCrecimientoServiceImpl implements SeguimientoCrecimientoService {
    private final SeguimientoCrecimientoRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private SeguimientoCrecimiento buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<SeguimientoCrecimientoResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public SeguimientoCrecimientoResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public SeguimientoCrecimientoResponseDTO crear(SeguimientoCrecimientoRequestDTO r) { SeguimientoCrecimiento e = new SeguimientoCrecimiento(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public SeguimientoCrecimientoResponseDTO actualizar(Long id, SeguimientoCrecimientoRequestDTO r) { SeguimientoCrecimiento e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(SeguimientoCrecimiento e, SeguimientoCrecimientoRequestDTO r) {
        if (r.getBovinoId() != null && em.find(Bovino.class, r.getBovinoId()) == null) throw new ResourceNotFoundException("bovino_id no encontrado");
        if (r.getEvaluadorId() != null && em.find(Usuario.class, r.getEvaluadorId()) == null) throw new ResourceNotFoundException("evaluador_id no encontrado");
        e.setBovino(r.getBovinoId() == null ? null : em.find(Bovino.class, r.getBovinoId()));
        e.setFechaEvaluacion(r.getFechaEvaluacion());
        e.setAlturaCruzCm(r.getAlturaCruzCm());
        e.setPerimetroToracicoCm(r.getPerimetroToracicoCm());
        e.setPesoEstimadoKg(r.getPesoEstimadoKg());
        e.setEvaluador(r.getEvaluadorId() == null ? null : em.find(Usuario.class, r.getEvaluadorId()));
    }
    private SeguimientoCrecimientoResponseDTO convertir(SeguimientoCrecimiento e) {
        SeguimientoCrecimientoResponseDTO out = new SeguimientoCrecimientoResponseDTO();
        out.setId(e.getId());
        out.setCreatedAt(e.getCreatedAt());
        out.setBovinoId(e.getBovino() == null ? null : e.getBovino().getId());
        out.setFechaEvaluacion(e.getFechaEvaluacion());
        out.setAlturaCruzCm(e.getAlturaCruzCm());
        out.setPerimetroToracicoCm(e.getPerimetroToracicoCm());
        out.setPesoEstimadoKg(e.getPesoEstimadoKg());
        out.setEvaluadorId(e.getEvaluador() == null ? null : e.getEvaluador().getId());
        return out;
    }
}
