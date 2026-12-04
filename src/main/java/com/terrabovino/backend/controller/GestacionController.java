package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.GestacionRequestDTO;
import com.terrabovino.backend.dto.response.GestacionResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.GestacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/gestaciones")
public class GestacionController {
    private final GestacionService service;
    @GetMapping public List<GestacionResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public GestacionResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<GestacionResponseDTO> crear(@Valid @RequestBody GestacionRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public GestacionResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody GestacionRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
