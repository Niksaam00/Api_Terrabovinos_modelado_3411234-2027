package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.VentaGanadoRequestDTO;
import com.terrabovino.backend.dto.response.VentaGanadoResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.VentaGanadoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/ventas-ganado")
public class VentaGanadoController {
    private final VentaGanadoService service;
    @GetMapping public List<VentaGanadoResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public VentaGanadoResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<VentaGanadoResponseDTO> crear(@Valid @RequestBody VentaGanadoRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public VentaGanadoResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody VentaGanadoRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
