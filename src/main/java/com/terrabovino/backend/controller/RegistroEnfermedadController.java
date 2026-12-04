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

import com.terrabovino.backend.dto.request.RegistroEnfermedadRequestDTO;
import com.terrabovino.backend.dto.response.RegistroEnfermedadResponseDTO;
import com.terrabovino.backend.service.RegistroEnfermedadService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/registro-enfermedades")
public class RegistroEnfermedadController {
    private final RegistroEnfermedadService service;
    @GetMapping public List<RegistroEnfermedadResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public RegistroEnfermedadResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<RegistroEnfermedadResponseDTO> crear(@Valid @RequestBody RegistroEnfermedadRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public RegistroEnfermedadResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody RegistroEnfermedadRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
