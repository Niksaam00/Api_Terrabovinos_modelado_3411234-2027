package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.RotacionPotreroRequestDTO;
import com.terrabovino.backend.dto.response.RotacionPotreroResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.RotacionPotreroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/rotaciones-potrero")
public class RotacionPotreroController {
    private final RotacionPotreroService service;
    @GetMapping public List<RotacionPotreroResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public RotacionPotreroResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<RotacionPotreroResponseDTO> crear(@Valid @RequestBody RotacionPotreroRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public RotacionPotreroResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody RotacionPotreroRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
