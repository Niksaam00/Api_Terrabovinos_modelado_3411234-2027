package com.terrabovino.backend.service.impl;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.terrabovino.backend.dto.request.PrestamoReproductorRequestDTO;
import com.terrabovino.backend.dto.response.PrestamoReproductorResponseDTO;
import com.terrabovino.backend.exception.ResourceNotFoundException;
import com.terrabovino.backend.model.PrestamoReproductor;
import com.terrabovino.backend.repository.PrestamoReproductorRepository;
import com.terrabovino.backend.service.PrestamoReproductorService;

import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class PrestamoReproductorServiceImpl implements PrestamoReproductorService {
private final PrestamoReproductorRepository repo;
public List<PrestamoReproductorResponseDTO> listar() { return repo.findAll().stream().map(this::convertir).toList(); }
public PrestamoReproductorResponseDTO actualizar(Long id,PrestamoReproductorRequestDTO r) { var e=repo.findById(id).orElseThrow(()->new ResourceNotFoundException("Registro no encontrado")); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public PrestamoReproductorResponseDTO guardar(PrestamoReproductorRequestDTO r) { var e=new PrestamoReproductor(); aplicar(e,r); return convertir(repo.saveAndFlush(e)); }
public void eliminar(Long id) { repo.deleteById(id); }
private void aplicar(PrestamoReproductor e,PrestamoReproductorRequestDTO r) {
        e.setToroId(r.getToroId());
        e.setModalidadPrestamo(r.getModalidadPrestamo());
        e.setNumeroHembrasAprox(r.getNumeroHembrasAprox());
        e.setFechaInicio(r.getFechaInicio());
        e.setFechaFin(r.getFechaFin());
        e.setGuiaMovilizacion(r.getGuiaMovilizacion());
        e.setCondicionesAcordadas(r.getCondicionesAcordadas());
}
private PrestamoReproductorResponseDTO convertir(PrestamoReproductor e) { var o=new PrestamoReproductorResponseDTO();
        o.setId(e.getId());
        o.setToroId(e.getToroId());
        o.setModalidadPrestamo(e.getModalidadPrestamo());
        o.setNumeroHembrasAprox(e.getNumeroHembrasAprox());
        o.setFechaInicio(e.getFechaInicio());
        o.setFechaFin(e.getFechaFin());
        o.setGuiaMovilizacion(e.getGuiaMovilizacion());
        o.setCondicionesAcordadas(e.getCondicionesAcordadas());
        o.setCreatedAt(e.getCreatedAt());
return o; }
}
