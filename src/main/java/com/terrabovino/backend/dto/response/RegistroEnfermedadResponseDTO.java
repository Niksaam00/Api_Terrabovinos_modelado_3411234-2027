package com.terrabovino.backend.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class RegistroEnfermedadResponseDTO {
    private Long id;
    private Long bovinoId;
    private String enfermedadNombre;
    private LocalDate fechaDeteccion;
    private String severidad;
    private Boolean requiereAislamiento;
    private String signosClinicos;
    private Long reportadoPorId;
    private LocalDateTime createdAt;
}
