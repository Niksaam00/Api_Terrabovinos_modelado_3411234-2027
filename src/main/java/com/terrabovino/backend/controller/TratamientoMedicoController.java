package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.TratamientoMedicoRequestDTO;
import com.terrabovino.backend.dto.response.TratamientoMedicoResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.TratamientoMedicoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/tratamientos-medicos")
public class TratamientoMedicoController {
    private final TratamientoMedicoService service;
    @GetMapping public List<TratamientoMedicoResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public TratamientoMedicoResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<TratamientoMedicoResponseDTO> crear(@Valid @RequestBody TratamientoMedicoRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public TratamientoMedicoResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody TratamientoMedicoRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
