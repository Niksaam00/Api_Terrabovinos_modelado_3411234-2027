package com.terrabovino.backend.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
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
