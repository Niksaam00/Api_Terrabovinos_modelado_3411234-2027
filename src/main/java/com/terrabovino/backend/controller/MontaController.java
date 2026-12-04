package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.MontaRequestDTO;
import com.terrabovino.backend.dto.response.MontaResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.MontaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/montas")
public class MontaController {
    private final MontaService service;
    @GetMapping public List<MontaResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public MontaResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<MontaResponseDTO> crear(@Valid @RequestBody MontaRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public MontaResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody MontaRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
