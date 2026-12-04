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

import com.terrabovino.backend.dto.request.NotificacionRequestDTO;
import com.terrabovino.backend.dto.response.NotificacionResponseDTO;
import com.terrabovino.backend.service.NotificacionService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
@RestController @RequiredArgsConstructor @RequestMapping("/api/v1/notificaciones")
public class NotificacionController {
private final NotificacionService service;
private final Bloque3Guard guard;
@GetMapping public List<NotificacionResponseDTO> listar(HttpServletRequest req) { guard.admin(req); return service.listar(); }
@PutMapping("/{id}") public NotificacionResponseDTO actualizar(HttpServletRequest req,@PathVariable Long id,@Valid @RequestBody NotificacionRequestDTO r) { guard.admin(req); return service.actualizar(id,r); }
@PostMapping public NotificacionResponseDTO guardar(HttpServletRequest req,@Valid @RequestBody NotificacionRequestDTO r) { guard.admin(req); return service.guardar(r); }
@DeleteMapping("/{id}") public void eliminar(HttpServletRequest req,@PathVariable Long id) { guard.admin(req); service.eliminar(id); }
}
