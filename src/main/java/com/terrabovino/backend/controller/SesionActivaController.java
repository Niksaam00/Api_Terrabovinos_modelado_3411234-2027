package com.terrabovino.backend.controller;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.terrabovino.backend.dto.response.SesionActivaResponseDTO;
import com.terrabovino.backend.service.SesionActivaService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
@RestController @RequiredArgsConstructor @RequestMapping("/api/v1/sesiones-activas")
public class SesionActivaController {
private final SesionActivaService service;
private final Bloque3Guard guard;
@GetMapping public List<SesionActivaResponseDTO> listar(HttpServletRequest req) { guard.admin(req); return service.listar(); }
}
