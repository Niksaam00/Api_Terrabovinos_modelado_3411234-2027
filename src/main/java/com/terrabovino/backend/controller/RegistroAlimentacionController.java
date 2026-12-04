package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.RegistroAlimentacionRequestDTO;
import com.terrabovino.backend.dto.response.RegistroAlimentacionResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.RegistroAlimentacionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/registro-alimentacion")
public class RegistroAlimentacionController {
    private final RegistroAlimentacionService service;
    @GetMapping public List<RegistroAlimentacionResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public RegistroAlimentacionResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<RegistroAlimentacionResponseDTO> crear(@Valid @RequestBody RegistroAlimentacionRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public RegistroAlimentacionResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody RegistroAlimentacionRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
