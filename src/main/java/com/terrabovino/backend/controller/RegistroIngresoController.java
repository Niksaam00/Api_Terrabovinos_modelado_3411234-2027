package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.RegistroIngresoRequestDTO;
import com.terrabovino.backend.dto.response.RegistroIngresoResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.RegistroIngresoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/registro-ingresos")
public class RegistroIngresoController {
    private final RegistroIngresoService service;
    @GetMapping public List<RegistroIngresoResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public RegistroIngresoResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<RegistroIngresoResponseDTO> crear(@Valid @RequestBody RegistroIngresoRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public RegistroIngresoResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody RegistroIngresoRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
