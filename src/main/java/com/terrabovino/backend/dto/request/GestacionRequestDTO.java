package com.terrabovino.backend.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;
@Data
public class GestacionRequestDTO {
    @NotNull
    @Positive
    private Long hembraId;
    @NotNull
    private LocalDate fechaConfirmacion;
    @NotBlank
    @Pattern(regexp = "Palpacion|Ecografia|Analisis Sanguineo")
    private String metodoDiagnostico;
    @NotNull
    private Integer diasGestacionEstimados;
    @NotNull
    private LocalDate fechaProbableParto;
    @Positive
    private Long veterinarioId;
    @Pattern(regexp = "En Curso|Parto Normal|Aborto|Interrumpida")
    private String estadoGestacion;
}
