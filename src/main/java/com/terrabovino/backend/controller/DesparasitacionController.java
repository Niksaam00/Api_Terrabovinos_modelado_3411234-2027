package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.DesparasitacionRequestDTO;
import com.terrabovino.backend.dto.response.DesparasitacionResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.DesparasitacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/desparasitaciones")
public class DesparasitacionController {
    private final DesparasitacionService service;
    @GetMapping public List<DesparasitacionResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public DesparasitacionResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<DesparasitacionResponseDTO> crear(@Valid @RequestBody DesparasitacionRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public DesparasitacionResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody DesparasitacionRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
