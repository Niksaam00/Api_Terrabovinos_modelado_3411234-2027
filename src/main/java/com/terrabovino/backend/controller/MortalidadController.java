package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.MortalidadRequestDTO;
import com.terrabovino.backend.dto.response.MortalidadResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.MortalidadService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/mortalidad")
public class MortalidadController {
    private final MortalidadService service;
    @GetMapping public List<MortalidadResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public MortalidadResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<MortalidadResponseDTO> crear(@Valid @RequestBody MortalidadRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public MortalidadResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody MortalidadRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
