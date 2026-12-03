package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.RegistroEnfermedadRequestDTO;
import com.terrabovino.backend.dto.response.RegistroEnfermedadResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.RegistroEnfermedadService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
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
