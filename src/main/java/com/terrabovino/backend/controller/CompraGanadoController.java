package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.CompraGanadoRequestDTO;
import com.terrabovino.backend.dto.response.CompraGanadoResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.CompraGanadoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/compras-ganado")
public class CompraGanadoController {
    private final CompraGanadoService service;
    @GetMapping public List<CompraGanadoResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public CompraGanadoResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<CompraGanadoResponseDTO> crear(@Valid @RequestBody CompraGanadoRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public CompraGanadoResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody CompraGanadoRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
