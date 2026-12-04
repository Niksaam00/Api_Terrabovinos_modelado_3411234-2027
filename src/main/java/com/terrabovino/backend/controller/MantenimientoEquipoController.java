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

import com.terrabovino.backend.dto.request.MantenimientoEquipoRequestDTO;
import com.terrabovino.backend.dto.response.MantenimientoEquipoResponseDTO;
import com.terrabovino.backend.service.MantenimientoEquipoService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
@RestController @RequiredArgsConstructor @RequestMapping("/api/v1/mantenimiento-equipos")
public class MantenimientoEquipoController {
private final MantenimientoEquipoService service;
private final Bloque3Guard guard;
@GetMapping public List<MantenimientoEquipoResponseDTO> listar(HttpServletRequest req) { guard.admin(req); return service.listar(); }
@PutMapping("/{id}") public MantenimientoEquipoResponseDTO actualizar(HttpServletRequest req,@PathVariable Long id,@Valid @RequestBody MantenimientoEquipoRequestDTO r) { guard.admin(req); return service.actualizar(id,r); }
@PostMapping public MantenimientoEquipoResponseDTO guardar(HttpServletRequest req,@Valid @RequestBody MantenimientoEquipoRequestDTO r) { guard.admin(req); return service.guardar(r); }
@DeleteMapping("/{id}") public void eliminar(HttpServletRequest req,@PathVariable Long id) { guard.admin(req); service.eliminar(id); }
}
