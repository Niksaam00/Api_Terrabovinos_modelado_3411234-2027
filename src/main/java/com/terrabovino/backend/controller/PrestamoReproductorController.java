package com.terrabovino.backend.controller;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.terrabovino.backend.dto.request.PrestamoReproductorRequestDTO;
import com.terrabovino.backend.dto.response.PrestamoReproductorResponseDTO;
import com.terrabovino.backend.service.PrestamoReproductorService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
@RestController @RequiredArgsConstructor @RequestMapping("/api/v1/prestamo-reproductores")
public class PrestamoReproductorController {
private final PrestamoReproductorService service;
private final Bloque3Guard guard;
@GetMapping public List<PrestamoReproductorResponseDTO> listar(HttpServletRequest req) { guard.admin(req); return service.listar(); }
@PutMapping("/{id}") public PrestamoReproductorResponseDTO actualizar(HttpServletRequest req,@PathVariable Long id,@Valid @RequestBody PrestamoReproductorRequestDTO r) { guard.admin(req); return service.actualizar(id,r); }
@PostMapping public PrestamoReproductorResponseDTO guardar(HttpServletRequest req,@Valid @RequestBody PrestamoReproductorRequestDTO r) { guard.admin(req); return service.guardar(r); }
@DeleteMapping("/{id}") public void eliminar(HttpServletRequest req,@PathVariable Long id) { guard.admin(req); service.eliminar(id); }
}
