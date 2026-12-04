package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.InsumoRequestDTO;
import com.terrabovino.backend.dto.response.InsumoResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.InsumoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/insumos")
public class InsumoController {
    private final InsumoService service;
    @GetMapping public List<InsumoResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public InsumoResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<InsumoResponseDTO> crear(@Valid @RequestBody InsumoRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public InsumoResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody InsumoRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
