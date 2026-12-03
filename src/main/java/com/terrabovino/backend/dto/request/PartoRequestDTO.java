package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
@Data
public class PartoRequestDTO {
    @NotNull
    @Positive
    private Long hembraId;
    @NotNull
    private LocalDate fechaParto;
    @Pattern(regexp = "Eutocico|Distocico|Cesarea")
    private String tipoParto;
    private Integer numeroCrias;
    @Size(max = 50)
    private String condicionMadre;
    private Boolean asistenciaVeterinaria;
    private String observaciones;
}
