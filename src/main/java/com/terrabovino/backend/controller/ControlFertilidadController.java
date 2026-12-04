package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.ControlFertilidadRequestDTO;
import com.terrabovino.backend.dto.response.ControlFertilidadResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.ControlFertilidadService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/control-fertilidad")
public class ControlFertilidadController {
    private final ControlFertilidadService service;
    @GetMapping public List<ControlFertilidadResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public ControlFertilidadResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<ControlFertilidadResponseDTO> crear(@Valid @RequestBody ControlFertilidadRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public ControlFertilidadResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody ControlFertilidadRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
