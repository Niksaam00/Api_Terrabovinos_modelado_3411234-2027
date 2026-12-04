package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.NacimientoRequestDTO;
import com.terrabovino.backend.dto.response.NacimientoResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.NacimientoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/nacimientos")
public class NacimientoController {
    private final NacimientoService service;
    @GetMapping public List<NacimientoResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public NacimientoResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<NacimientoResponseDTO> crear(@Valid @RequestBody NacimientoRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public NacimientoResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody NacimientoRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
