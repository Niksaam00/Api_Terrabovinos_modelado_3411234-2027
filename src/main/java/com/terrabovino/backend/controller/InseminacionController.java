package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.InseminacionRequestDTO;
import com.terrabovino.backend.dto.response.InseminacionResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.InseminacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/inseminaciones")
public class InseminacionController {
    private final InseminacionService service;
    @GetMapping public List<InseminacionResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public InseminacionResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<InseminacionResponseDTO> crear(@Valid @RequestBody InseminacionRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public InseminacionResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody InseminacionRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
