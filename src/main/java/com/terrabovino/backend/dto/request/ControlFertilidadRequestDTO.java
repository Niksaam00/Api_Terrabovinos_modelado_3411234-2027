package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
@Data
public class ControlFertilidadRequestDTO {
    @NotNull
    @Positive
    private Long hembraId;
    @NotNull
    private LocalDate fechaEvaluacion;
    @NotNull
    @Size(max = 100)
    private String condicionUterina;
    @NotNull
    @Size(max = 100)
    private String estadoOvario;
    private Boolean aptaReproduccion;
    @Positive
    private Long veterinarioId;
}
