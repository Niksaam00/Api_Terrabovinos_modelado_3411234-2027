package com.terrabovino.backend.controller;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
@RestController @RequiredArgsConstructor
public class RolesBloque3Controller { private final JdbcTemplate db; private final Bloque3Guard guard;
@GetMapping("/api/v1/roles-bloque3") public List<Map<String,Object>> listar(HttpServletRequest req) {guard.admin(req);return db.queryForList("SELECT id,nombre FROM roles ORDER BY nombre");} }
