package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.ControlVeterinarioRequestDTO;
import com.terrabovino.backend.dto.response.ControlVeterinarioResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.ControlVeterinarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/controles-veterinarios")
public class ControlVeterinarioController {
    private final ControlVeterinarioService service;
    @GetMapping public List<ControlVeterinarioResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public ControlVeterinarioResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<ControlVeterinarioResponseDTO> crear(@Valid @RequestBody ControlVeterinarioRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public ControlVeterinarioResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody ControlVeterinarioRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
