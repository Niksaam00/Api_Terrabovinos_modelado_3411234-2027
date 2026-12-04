package com.terrabovino.backend.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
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
