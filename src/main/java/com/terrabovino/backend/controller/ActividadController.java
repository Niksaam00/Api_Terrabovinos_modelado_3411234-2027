package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.ActividadRequestDTO;
import com.terrabovino.backend.dto.response.ActividadResponseDTO;
import com.terrabovino.backend.service.ActividadService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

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
