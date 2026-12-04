package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.CompraInsumoRequestDTO;
import com.terrabovino.backend.dto.response.CompraInsumoResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.CompraInsumoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/compras-insumos")
public class CompraInsumoController {
    private final CompraInsumoService service;
    @GetMapping public List<CompraInsumoResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public CompraInsumoResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<CompraInsumoResponseDTO> crear(@Valid @RequestBody CompraInsumoRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public CompraInsumoResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody CompraInsumoRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
