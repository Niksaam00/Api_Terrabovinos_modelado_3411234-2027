package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.ConsumoAguaRequestDTO;
import com.terrabovino.backend.dto.response.ConsumoAguaResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.ConsumoAguaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/consumo-agua")
public class ConsumoAguaController {
    private final ConsumoAguaService service;
    @GetMapping public List<ConsumoAguaResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public ConsumoAguaResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<ConsumoAguaResponseDTO> crear(@Valid @RequestBody ConsumoAguaRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public ConsumoAguaResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody ConsumoAguaRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
