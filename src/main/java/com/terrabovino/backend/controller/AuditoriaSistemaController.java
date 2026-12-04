package com.terrabovino.backend.controller;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.terrabovino.backend.dto.response.AuditoriaSistemaResponseDTO;
import com.terrabovino.backend.service.AuditoriaSistemaService;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
@RestController @RequiredArgsConstructor @RequestMapping("/api/v1/auditoria-sistema")
public class AuditoriaSistemaController {
private final AuditoriaSistemaService service;
private final Bloque3Guard guard;
@GetMapping public List<AuditoriaSistemaResponseDTO> listar(HttpServletRequest req) { guard.admin(req); return service.listar(); }
}
