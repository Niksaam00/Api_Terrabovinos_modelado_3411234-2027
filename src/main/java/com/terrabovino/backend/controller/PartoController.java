package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.PartoRequestDTO;
import com.terrabovino.backend.dto.response.PartoResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.PartoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/partos")
public class PartoController {
    private final PartoService service;
    @GetMapping public List<PartoResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public PartoResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<PartoResponseDTO> crear(@Valid @RequestBody PartoRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public PartoResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody PartoRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
