package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.DesteteRequestDTO;
import com.terrabovino.backend.dto.response.DesteteResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.DesteteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/destetes")
public class DesteteController {
    private final DesteteService service;
    @GetMapping public List<DesteteResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public DesteteResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<DesteteResponseDTO> crear(@Valid @RequestBody DesteteRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public DesteteResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody DesteteRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
