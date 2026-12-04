package com.terrabovino.backend.service.impl;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.terrabovino.backend.dto.request.PesajeRequestDTO;
import com.terrabovino.backend.dto.response.PesajeResponseDTO;
import com.terrabovino.backend.model.Pesaje;
import com.terrabovino.backend.repository.BovinoRepository;
import com.terrabovino.backend.repository.PesajeRepository;
import com.terrabovino.backend.repository.UsuarioRepository;
import com.terrabovino.backend.service.PesajeService;

import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor @Transactional
public class PesajeServiceImpl implements PesajeService {
 private final PesajeRepository repo;
 private final BovinoRepository bovinos;
 private final UsuarioRepository usuarios;
 private Pesaje buscar(Long id){return repo.findById(id).orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Pesaje no encontrado"));}
 private PesajeResponseDTO dto(Pesaje p){return new PesajeResponseDTO(p.getId(),p.getBovino().getId(),p.getFechaPesaje(),p.getPesoKg(),p.getCondicionCorporal(),p.getObservaciones(),p.getGananciaDiariaKg());}
 @Transactional(readOnly=true) public List<PesajeResponseDTO> listar(){return repo.findAllByOrderByFechaPesajeDescIdDesc().stream().map(this::dto).toList();}
 public PesajeResponseDTO guardar(Long id,PesajeRequestDTO r,Long usuario){
 Pesaje p=id==null?new Pesaje():buscar(id);
 p.setBovino(bovinos.findById(r.bovinoId()).orElseThrow(()->new ResponseStatusException(HttpStatus.BAD_REQUEST,"Bovino no encontrado")));
 p.setFechaPesaje(r.fechaPesaje());p.setPesoKg(r.pesoKg());p.setCondicionCorporal(r.condicionCorporal());p.setObservaciones(r.observaciones());p.setGananciaDiariaKg(null);
 if(id==null){p.setCreatedAt(LocalDateTime.now());p.setResponsable(usuarios.findById(usuario).orElseThrow(()->new ResponseStatusException(HttpStatus.UNAUTHORIZED)));}
 return dto(repo.save(p));}
 public void eliminar(Long id){repo.delete(buscar(id));}
}
