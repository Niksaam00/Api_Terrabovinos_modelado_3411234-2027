package com.terrabovino.backend.controller;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.terrabovino.backend.dto.request.PesajeRequestDTO;
import com.terrabovino.backend.dto.response.PesajeResponseDTO;
import com.terrabovino.backend.service.PesajeService;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
@RestController @RequiredArgsConstructor @RequestMapping("/api/v1/pesajes")
public class PesajeController {
 private final PesajeService service;
 @GetMapping public List<PesajeResponseDTO> listar(){return service.listar();}
 @PostMapping public ResponseEntity<PesajeResponseDTO> crear(@Valid @RequestBody PesajeRequestDTO r,HttpSession s){return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(null,r,(Long)s.getAttribute("tbUsuarioId")));}
 @PutMapping("/{id}") public PesajeResponseDTO actualizar(@PathVariable Long id,@Valid @RequestBody PesajeRequestDTO r,HttpSession s){return service.guardar(id,r,(Long)s.getAttribute("tbUsuarioId"));}
 @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id){service.eliminar(id);return ResponseEntity.noContent().build();}
}
