package com.terrabovino.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.terrabovino.backend.dto.request.ActividadRequestDTO;
import com.terrabovino.backend.dto.response.ActividadResponseDTO;
import com.terrabovino.backend.service.ActividadService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/actividades")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ActividadController {

    private final ActividadService actividadService;

    @GetMapping
    public ResponseEntity<List<ActividadResponseDTO>> listarTodas() {
        return ResponseEntity.ok(actividadService.obtenerTodas());
    }

    @GetMapping("/finca/{fincaId}")
    public ResponseEntity<List<ActividadResponseDTO>> listarPorFinca(@PathVariable Long fincaId) {
        return ResponseEntity.ok(actividadService.obtenerPorFinca(fincaId));
    }

    @PostMapping
    public ResponseEntity<ActividadResponseDTO> crear(@Valid @RequestBody ActividadRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(actividadService.crear(request));
    }
}
