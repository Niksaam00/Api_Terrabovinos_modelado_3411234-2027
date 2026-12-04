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

import com.terrabovino.backend.dto.request.FincaRequestDTO;
import com.terrabovino.backend.dto.response.FincaResponseDTO;
import com.terrabovino.backend.service.FincaService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/fincas")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class FincaController {

    private final FincaService fincaService;

    @GetMapping
    public ResponseEntity<List<FincaResponseDTO>> listarTodas() {
        return ResponseEntity.ok(fincaService.obtenerTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FincaResponseDTO> obtenerPorId(@PathVariable Long id) {
        return ResponseEntity.ok(fincaService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<FincaResponseDTO> crear(@Valid @RequestBody FincaRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(fincaService.guardar(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FincaResponseDTO> actualizar(@PathVariable Long id, @Valid @RequestBody FincaRequestDTO request) {
        return ResponseEntity.ok(fincaService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        fincaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
