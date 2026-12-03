package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.ProduccionLecheRequestDTO;
import com.terrabovino.backend.dto.response.ProduccionLecheResponseDTO;
import com.terrabovino.backend.service.ProduccionLecheService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/produccion-leche")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ProduccionLecheController {

    private final ProduccionLecheService produccionLecheService;

    @GetMapping
    public ResponseEntity<List<ProduccionLecheResponseDTO>> listarTodas() {
        return ResponseEntity.ok(produccionLecheService.obtenerTodas());
    }

    @GetMapping("/bovino/{bovinoId}")
    public ResponseEntity<List<ProduccionLecheResponseDTO>> listarPorBovino(@PathVariable Long bovinoId) {
        return ResponseEntity.ok(produccionLecheService.obtenerPorBovino(bovinoId));
    }

    @PostMapping
    public ResponseEntity<ProduccionLecheResponseDTO> registrar(@Valid @RequestBody ProduccionLecheRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(produccionLecheService.registrarProduccion(request));
    }
}
