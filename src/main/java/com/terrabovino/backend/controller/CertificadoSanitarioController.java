package com.terrabovino.backend.controller;

import com.terrabovino.backend.dto.request.CertificadoSanitarioRequestDTO;
import com.terrabovino.backend.dto.response.CertificadoSanitarioResponseDTO;
import java.util.List;
import com.terrabovino.backend.service.CertificadoSanitarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController @RequiredArgsConstructor
@RequestMapping("/api/v1/certificados-sanitarios")
public class CertificadoSanitarioController {
    private final CertificadoSanitarioService service;
    @GetMapping public List<CertificadoSanitarioResponseDTO> listar() { return service.obtenerTodos(); }
    @GetMapping("/{id}") public CertificadoSanitarioResponseDTO consultar(@PathVariable Long id) { return service.obtenerPorId(id); }
    @PostMapping public ResponseEntity<CertificadoSanitarioResponseDTO> crear(@Valid @RequestBody CertificadoSanitarioRequestDTO r) { return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(r)); }
    @PutMapping("/{id}") public CertificadoSanitarioResponseDTO actualizar(@PathVariable Long id, @Valid @RequestBody CertificadoSanitarioRequestDTO r) { return service.actualizar(id,r); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id) { service.eliminar(id); return ResponseEntity.noContent().build(); }
}
