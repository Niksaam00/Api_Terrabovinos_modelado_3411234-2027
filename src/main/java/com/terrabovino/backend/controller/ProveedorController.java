package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.ProveedorRequestDTO;
import com.terrabovino.backend.dto.response.ProveedorResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.ProveedorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/proveedores")
public class ProveedorController {
    private final ProveedorService service;
    @GetMapping public List<ProveedorResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public ProveedorResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<ProveedorResponseDTO> crear(@Valid @RequestBody ProveedorRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public ProveedorResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody ProveedorRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
