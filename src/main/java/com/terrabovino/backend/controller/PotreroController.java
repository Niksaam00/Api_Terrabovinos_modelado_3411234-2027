package com.terrabovino.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.terrabovino.backend.dto.request.PotreroRequestDTO;
import com.terrabovino.backend.dto.response.PotreroResponseDTO;
import com.terrabovino.backend.service.PotreroService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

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
