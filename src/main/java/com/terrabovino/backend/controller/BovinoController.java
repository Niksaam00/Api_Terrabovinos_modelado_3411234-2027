package com.terrabovino.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.terrabovino.backend.dto.request.BovinoRequestDTO;
import com.terrabovino.backend.dto.response.BovinoResponseDTO;
import com.terrabovino.backend.service.BovinoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/bovinos")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class BovinoController {

    private final BovinoService bovinoService;

    @GetMapping
    public ResponseEntity<List<BovinoResponseDTO>> listarTodos() {
        return ResponseEntity.ok(bovinoService.obtenerTodos());
    }

    @GetMapping("/finca/{fincaId}")
    public ResponseEntity<List<BovinoResponseDTO>> listarPorFinca(@PathVariable Long fincaId) {
        return ResponseEntity.ok(bovinoService.obtenerPorFinca(fincaId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BovinoResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(bovinoService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<BovinoResponseDTO> crear(@Valid @RequestBody BovinoRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bovinoService.guardar(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BovinoResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody BovinoRequestDTO request) {
        return ResponseEntity.ok(bovinoService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        bovinoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
