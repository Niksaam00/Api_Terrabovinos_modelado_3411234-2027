package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.RegistroAlimentacionRequestDTO;
import com.terrabovino.backend.dto.response.RegistroAlimentacionResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Finca;
import com.terrabovino.backend.model.Insumo;
import com.terrabovino.backend.model.Lote;
import com.terrabovino.backend.model.Potrero;
import com.terrabovino.backend.model.RegistroAlimentacion;
import com.terrabovino.backend.model.Usuario;
import com.terrabovino.backend.repository.RegistroAlimentacionRepository;
import com.terrabovino.backend.service.RegistroAlimentacionService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class RegistroAlimentacionServiceImpl implements RegistroAlimentacionService {
    private final RegistroAlimentacionRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private RegistroAlimentacion buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<RegistroAlimentacionResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public RegistroAlimentacionResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public RegistroAlimentacionResponseDTO crear(RegistroAlimentacionRequestDTO r) { RegistroAlimentacion e = new RegistroAlimentacion(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public RegistroAlimentacionResponseDTO actualizar(Long id, RegistroAlimentacionRequestDTO r) { RegistroAlimentacion e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(RegistroAlimentacion e, RegistroAlimentacionRequestDTO r) {
        if (r.getFincaId() != null && em.find(Finca.class, r.getFincaId()) == null) throw new ResourceNotFoundException("finca_id no encontrado");
        e.setFinca(r.getFincaId() == null ? null : em.find(Finca.class, r.getFincaId()));
        if (r.getLoteId() != null && em.find(Lote.class, r.getLoteId()) == null) throw new ResourceNotFoundException("lote_id no encontrado");
        e.setLote(r.getLoteId() == null ? null : em.find(Lote.class, r.getLoteId()));
        if (r.getPotreroId() != null && em.find(Potrero.class, r.getPotreroId()) == null) throw new ResourceNotFoundException("potrero_id no encontrado");
        e.setPotrero(r.getPotreroId() == null ? null : em.find(Potrero.class, r.getPotreroId()));
        if (r.getInsumoId() != null && em.find(Insumo.class, r.getInsumoId()) == null) throw new ResourceNotFoundException("insumo_id no encontrado");
        e.setInsumo(r.getInsumoId() == null ? null : em.find(Insumo.class, r.getInsumoId()));
        e.setFechaSuministro(r.getFechaSuministro());
        e.setCantidadSuministrada(r.getCantidadSuministrada());
        e.setUnidadMedida(r.getUnidadMedida());
        e.setCostoTotal(r.getCostoTotal());
        if (r.getResponsableId() != null && em.find(Usuario.class, r.getResponsableId()) == null) throw new ResourceNotFoundException("responsable_id no encontrado");
        e.setResponsable(r.getResponsableId() == null ? null : em.find(Usuario.class, r.getResponsableId()));
        e.setObservaciones(r.getObservaciones());
    }
    private RegistroAlimentacionResponseDTO convertir(RegistroAlimentacion e) {
        RegistroAlimentacionResponseDTO out = new RegistroAlimentacionResponseDTO();
        out.setId(e.getId());
        out.setFincaId(e.getFinca() == null ? null : e.getFinca().getId());
        out.setLoteId(e.getLote() == null ? null : e.getLote().getId());
        out.setPotreroId(e.getPotrero() == null ? null : e.getPotrero().getId());
        out.setInsumoId(e.getInsumo() == null ? null : e.getInsumo().getId());
        out.setFechaSuministro(e.getFechaSuministro());
        out.setCantidadSuministrada(e.getCantidadSuministrada());
        out.setUnidadMedida(e.getUnidadMedida());
        out.setCostoTotal(e.getCostoTotal());
        out.setResponsableId(e.getResponsable() == null ? null : e.getResponsable().getId());
        out.setObservaciones(e.getObservaciones());
        out.setCreatedAt(e.getCreatedAt());
        return out;
    }
}
