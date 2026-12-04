package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.ProduccionCarneRequestDTO;
import com.terrabovino.backend.dto.response.ProduccionCarneResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.ProduccionCarneService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/produccion-carne")
public class ProduccionCarneController {
    private final ProduccionCarneService service;
    @GetMapping public List<ProduccionCarneResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public ProduccionCarneResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<ProduccionCarneResponseDTO> crear(@Valid @RequestBody ProduccionCarneRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public ProduccionCarneResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody ProduccionCarneRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
