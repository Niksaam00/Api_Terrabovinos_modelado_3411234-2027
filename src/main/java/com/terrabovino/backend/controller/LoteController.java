package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.LoteRequestDTO;
import com.terrabovino.backend.dto.response.LoteResponseDTO;
import com.terrabovino.backend.service.LoteService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/lotes")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class LoteController {

    private final LoteService loteService;

    @GetMapping
    public ResponseEntity<List<LoteResponseDTO>> listarTodos() {
        return ResponseEntity.ok(loteService.obtenerTodos());
    }

    @GetMapping("/finca/{fincaId}")
    public ResponseEntity<List<LoteResponseDTO>> listarPorFinca(@PathVariable Long fincaId) {
        return ResponseEntity.ok(loteService.obtenerPorFinca(fincaId));
    }

    @PostMapping
    public ResponseEntity<LoteResponseDTO> crear(@Valid @RequestBody LoteRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(loteService.crear(request));
    }
}
