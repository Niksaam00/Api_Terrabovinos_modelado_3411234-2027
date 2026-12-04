package com.terrabovino.backend.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class AnalisisLaboratorioResponseDTO {
    private Long id;
    private Long bovinoId;
    private String tipoAnalisis;
    private LocalDate fechaMuestreo;
    private String laboratorioNombre;
    private String resultadoDiagnostico;
    private String archivoResultadoUrl;
    private LocalDateTime createdAt;
}
