package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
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
