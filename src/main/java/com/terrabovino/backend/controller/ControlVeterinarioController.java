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

import com.terrabovino.backend.dto.request.ControlVeterinarioRequestDTO;
import com.terrabovino.backend.dto.response.ControlVeterinarioResponseDTO;
import com.terrabovino.backend.service.ControlVeterinarioService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/controles-veterinarios")
public class ControlVeterinarioController {
    private final ControlVeterinarioService service;
    @GetMapping public List<ControlVeterinarioResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public ControlVeterinarioResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<ControlVeterinarioResponseDTO> crear(@Valid @RequestBody ControlVeterinarioRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public ControlVeterinarioResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody ControlVeterinarioRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
