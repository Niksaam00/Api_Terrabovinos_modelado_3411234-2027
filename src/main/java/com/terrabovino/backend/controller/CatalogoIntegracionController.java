package com.terrabovino.backend.controller;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;
@RestController @RequiredArgsConstructor @RequestMapping("/api/v1/catalogos")
public class CatalogoIntegracionController {
 private final JdbcTemplate db;
 @GetMapping("/proveedores") public List<Map<String,Object>> proveedores(){return db.queryForList("SELECT id,nombre_empresa AS nombre FROM proveedores ORDER BY nombre_empresa");}
 @GetMapping("/clientes") public List<Map<String,Object>> clientes(){return db.queryForList("SELECT id,nombre_razon_social AS nombre FROM clientes ORDER BY nombre_razon_social");}
 @GetMapping("/insumos") public List<Map<String,Object>> insumos(){return db.queryForList("SELECT id,nombre FROM insumos ORDER BY nombre");}
}
