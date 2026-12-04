package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
@Data
public class AnalisisLaboratorioRequestDTO {
    @NotNull
    @Positive
    private Long bovinoId;
    @NotNull
    @Size(max = 100)
    private String tipoAnalisis;
    @NotNull
    private LocalDate fechaMuestreo;
    @NotNull
    @Size(max = 100)
    private String laboratorioNombre;
    @NotNull
    private String resultadoDiagnostico;
    @Size(max = 255)
    private String archivoResultadoUrl;
}
