package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.PotreroRequestDTO;
import com.terrabovino.backend.dto.response.PotreroResponseDTO;
import com.terrabovino.backend.service.PotreroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/potreros")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class PotreroController {

    private final PotreroService potreroService;

    @GetMapping
    public ResponseEntity<List<PotreroResponseDTO>> listarTodos() {
        return ResponseEntity.ok(potreroService.obtenerTodos());
    }

    @GetMapping("/finca/{fincaId}")
    public ResponseEntity<List<PotreroResponseDTO>> listarPorFinca(@PathVariable Long fincaId) {
        return ResponseEntity.ok(potreroService.obtenerPorFinca(fincaId));
    }

    @PostMapping
    public ResponseEntity<PotreroResponseDTO> crear(@Valid @RequestBody PotreroRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(potreroService.crear(request));
    }
    @PutMapping("/{id}")
    public ResponseEntity<PotreroResponseDTO> actualizar(@PathVariable Long id,@Valid @RequestBody PotreroRequestDTO request) {
        return ResponseEntity.ok(potreroService.actualizar(id,request));
    }
}
