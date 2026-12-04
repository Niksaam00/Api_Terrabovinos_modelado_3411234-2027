package com.terrabovino.backend.controller;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.terrabovino.backend.dto.response.CopiaSeguridadResponseDTO;
import com.terrabovino.backend.service.CopiaSeguridadService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
@RestController @RequiredArgsConstructor @RequestMapping("/api/v1/copias-seguridad")
public class CopiaSeguridadController {
private final CopiaSeguridadService service;
private final Bloque3Guard guard;
@GetMapping public List<CopiaSeguridadResponseDTO> listar(HttpServletRequest req) { guard.admin(req); return service.listar(); }
}
