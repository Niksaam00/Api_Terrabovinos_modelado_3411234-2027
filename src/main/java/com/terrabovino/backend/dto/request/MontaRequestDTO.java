package com.terrabovino.backend.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.Data;
@Data
public class MontaRequestDTO {
    @NotNull
    @Positive
    private Long hembraId;
    @NotNull
    @Positive
    private Long toroId;
    @NotNull
    private LocalDate fechaMonta;
    @Pattern(regexp = "Directa|Controlada")
    private String tipoMonta;
    @Positive
    private Long responsableId;
    private String observaciones;
}
