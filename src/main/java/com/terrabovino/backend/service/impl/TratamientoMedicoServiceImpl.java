package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.TratamientoMedicoRequestDTO;
import com.terrabovino.backend.dto.response.TratamientoMedicoResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Bovino;
import com.terrabovino.backend.model.TratamientoMedico;
import com.terrabovino.backend.model.Usuario;
import com.terrabovino.backend.repository.TratamientoMedicoRepository;
import com.terrabovino.backend.service.TratamientoMedicoService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class TratamientoMedicoServiceImpl implements TratamientoMedicoService {
    private final TratamientoMedicoRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private TratamientoMedico buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<TratamientoMedicoResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public TratamientoMedicoResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public TratamientoMedicoResponseDTO crear(TratamientoMedicoRequestDTO r) { TratamientoMedico e = new TratamientoMedico(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public TratamientoMedicoResponseDTO actualizar(Long id, TratamientoMedicoRequestDTO r) { TratamientoMedico e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(TratamientoMedico e, TratamientoMedicoRequestDTO r) {
        if (r.getBovinoId() != null && em.find(Bovino.class, r.getBovinoId()) == null) throw new ResourceNotFoundException("bovino_id no encontrado");
        if (r.getInsumoMedicamentoId() != null && db.queryForObject("SELECT COUNT(*) FROM insumos WHERE id = ?", Integer.class, r.getInsumoMedicamentoId()) == 0) throw new ResourceNotFoundException("insumo_medicamento_id no encontrado");
        if (r.getVeterinarioId() != null && em.find(Usuario.class, r.getVeterinarioId()) == null) throw new ResourceNotFoundException("veterinario_id no encontrado");
        e.setBovino(r.getBovinoId() == null ? null : em.find(Bovino.class, r.getBovinoId()));
        e.setDiagnostico(r.getDiagnostico());
        e.setInsumoMedicamentoId(r.getInsumoMedicamentoId());
        e.setDosis(r.getDosis());
        e.setDuracionDias(r.getDuracionDias());
        e.setFechaInicio(r.getFechaInicio());
        e.setDiasRetiroLeche(r.getDiasRetiroLeche() == null ? 0 : r.getDiasRetiroLeche());
        e.setDiasRetiroCarne(r.getDiasRetiroCarne() == null ? 0 : r.getDiasRetiroCarne());
        e.setVeterinario(r.getVeterinarioId() == null ? null : em.find(Usuario.class, r.getVeterinarioId()));
        e.setObservaciones(r.getObservaciones());
    }
    private TratamientoMedicoResponseDTO convertir(TratamientoMedico e) {
        TratamientoMedicoResponseDTO out = new TratamientoMedicoResponseDTO();
        out.setId(e.getId());
        out.setCreatedAt(e.getCreatedAt());
        out.setBovinoId(e.getBovino() == null ? null : e.getBovino().getId());
        out.setDiagnostico(e.getDiagnostico());
        out.setInsumoMedicamentoId(e.getInsumoMedicamentoId());
        out.setDosis(e.getDosis());
        out.setDuracionDias(e.getDuracionDias());
        out.setFechaInicio(e.getFechaInicio());
        out.setDiasRetiroLeche(e.getDiasRetiroLeche());
        out.setDiasRetiroCarne(e.getDiasRetiroCarne());
        out.setVeterinarioId(e.getVeterinario() == null ? null : e.getVeterinario().getId());
        out.setObservaciones(e.getObservaciones());
        return out;
    }
}
