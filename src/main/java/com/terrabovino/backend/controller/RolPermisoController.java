package com.terrabovino.backend.controller;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.terrabovino.backend.dto.request.RolPermisoRequestDTO;
import com.terrabovino.backend.dto.response.RolPermisoResponseDTO;
import com.terrabovino.backend.model.RolPermisoId;
import com.terrabovino.backend.service.RolPermisoService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
@RestController @RequiredArgsConstructor @RequestMapping("/api/v1/roles-permisos")
public class RolPermisoController {
private final RolPermisoService service;
private final Bloque3Guard guard;
@GetMapping public List<RolPermisoResponseDTO> listar(HttpServletRequest req) { guard.admin(req); return service.listar(); }
@PostMapping public RolPermisoResponseDTO guardar(HttpServletRequest req,@Valid @RequestBody RolPermisoRequestDTO r) { guard.admin(req); return service.guardar(r); }
@DeleteMapping("/{rolId}/{permisoId}") public void eliminar(HttpServletRequest req,@PathVariable Long rolId,@PathVariable Long permisoId) { guard.admin(req); service.eliminar(new RolPermisoId(rolId,permisoId)); }
}
