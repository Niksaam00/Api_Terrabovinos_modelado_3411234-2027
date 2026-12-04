package com.terrabovino.backend.service.impl;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.VentaGanadoRequestDTO;
import com.terrabovino.backend.dto.response.VentaGanadoResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.Usuario;
import com.terrabovino.backend.model.VentaGanado;
import com.terrabovino.backend.repository.VentaGanadoRepository;
import com.terrabovino.backend.service.VentaGanadoService;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class VentaGanadoServiceImpl implements VentaGanadoService {
    private final VentaGanadoRepository repo;
    private final EntityManager em;
    private final JdbcTemplate db;
    private VentaGanado buscar(Long id) { return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Registro no encontrado: " + id)); }
    @Override @Transactional(readOnly = true) public List<VentaGanadoResponseDTO> obtenerTodos() { return repo.findAll().stream().map(this::convertir).toList(); }
    @Override @Transactional(readOnly = true) public VentaGanadoResponseDTO obtenerPorId(Long id) { return convertir(buscar(id)); }
    @Override public VentaGanadoResponseDTO crear(VentaGanadoRequestDTO r) { VentaGanado e = new VentaGanado(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public VentaGanadoResponseDTO actualizar(Long id, VentaGanadoRequestDTO r) { VentaGanado e = buscar(id); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
    @Override public void eliminar(Long id) { repo.delete(buscar(id)); }
    private void aplicar(VentaGanado e, VentaGanadoRequestDTO r) {
        if (r.getClienteId() != null && db.queryForObject("SELECT COUNT(*) FROM clientes WHERE id = ?", Integer.class, r.getClienteId()) == 0) throw new ResourceNotFoundException("cliente_id no encontrado");
        if (r.getVendedorId() != null && em.find(Usuario.class, r.getVendedorId()) == null) throw new ResourceNotFoundException("vendedor_id no encontrado");
        e.setClienteId(r.getClienteId());
        e.setFechaSalida(r.getFechaSalida());
        e.setCantidadCabezas(r.getCantidadCabezas());
        e.setPesoBasculaKg(r.getPesoBasculaKg());
        e.setPrecioPactadoKg(r.getPrecioPactadoKg());
        e.setValorTotalLiquidado(r.getValorTotalLiquidado());
        e.setGuiaSanitariaIca(r.getGuiaSanitariaIca());
        e.setEstadoPago(r.getEstadoPago() == null ? "Pagado" : r.getEstadoPago());
        e.setVendedor(r.getVendedorId() == null ? null : em.find(Usuario.class, r.getVendedorId()));
    }
    private VentaGanadoResponseDTO convertir(VentaGanado e) {
        VentaGanadoResponseDTO out = new VentaGanadoResponseDTO();
        out.setId(e.getId());
        out.setCreatedAt(e.getCreatedAt());
        out.setClienteId(e.getClienteId());
        out.setFechaSalida(e.getFechaSalida());
        out.setCantidadCabezas(e.getCantidadCabezas());
        out.setPesoBasculaKg(e.getPesoBasculaKg());
        out.setPrecioPactadoKg(e.getPrecioPactadoKg());
        out.setValorTotalLiquidado(e.getValorTotalLiquidado());
        out.setGuiaSanitariaIca(e.getGuiaSanitariaIca());
        out.setEstadoPago(e.getEstadoPago());
        out.setVendedorId(e.getVendedor() == null ? null : e.getVendedor().getId());
        return out;
    }
}
