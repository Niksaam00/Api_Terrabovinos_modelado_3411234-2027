package com.terrabovino.backend.controller;
import com.terrabovino.backend.dto.request.PesajeRequestDTO;
import com.terrabovino.backend.dto.response.PesajeResponseDTO;
import com.terrabovino.backend.service.PesajeService;
import jakarta.validation.Valid;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.*;
import java.util.List;
@RestController @RequiredArgsConstructor @RequestMapping("/api/v1/pesajes")
public class PesajeController {
 private final PesajeService service;
 @GetMapping public List<PesajeResponseDTO> listar(){return service.listar();}
 @PostMapping public ResponseEntity<PesajeResponseDTO> crear(@Valid @RequestBody PesajeRequestDTO r,HttpSession s){return ResponseEntity.status(HttpStatus.CREATED).body(service.guardar(null,r,(Long)s.getAttribute("tbUsuarioId")));}
 @PutMapping("/{id}") public PesajeResponseDTO actualizar(@PathVariable Long id,@Valid @RequestBody PesajeRequestDTO r,HttpSession s){return service.guardar(id,r,(Long)s.getAttribute("tbUsuarioId"));}
 @DeleteMapping("/{id}") public ResponseEntity<Void> eliminar(@PathVariable Long id){service.eliminar(id);return ResponseEntity.noContent().build();}
}
