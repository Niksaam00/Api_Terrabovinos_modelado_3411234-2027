package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.MovimientoGanadoRequestDTO;
import com.terrabovino.backend.dto.response.MovimientoGanadoResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.MovimientoGanadoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/movimientos-ganado")
public class MovimientoGanadoController {
    private final MovimientoGanadoService service;
    @GetMapping public List<MovimientoGanadoResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public MovimientoGanadoResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<MovimientoGanadoResponseDTO> crear(@Valid @RequestBody MovimientoGanadoRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public MovimientoGanadoResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody MovimientoGanadoRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
