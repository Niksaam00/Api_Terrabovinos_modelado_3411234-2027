package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.AplicacionVitaminaRequestDTO;
import com.terrabovino.backend.dto.response.AplicacionVitaminaResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.AplicacionVitaminaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/aplicacion-vitaminas")
public class AplicacionVitaminaController {
    private final AplicacionVitaminaService service;
    @GetMapping public List<AplicacionVitaminaResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public AplicacionVitaminaResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<AplicacionVitaminaResponseDTO> crear(@Valid @RequestBody AplicacionVitaminaRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public AplicacionVitaminaResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody AplicacionVitaminaRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
