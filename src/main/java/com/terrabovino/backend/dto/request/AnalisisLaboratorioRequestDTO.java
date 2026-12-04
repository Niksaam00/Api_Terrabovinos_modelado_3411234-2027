package com.terrabovino.backend.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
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
