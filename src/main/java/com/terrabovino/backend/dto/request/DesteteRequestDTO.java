package com.terrabovino.backend.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
@Data
public class DesteteRequestDTO {
    @NotNull
    @Positive
    private Long bovinoId;
    @Positive
    private Long madreId;
    @NotNull
    private LocalDate fechaDestete;
    @NotNull
    @Digits(integer = 4, fraction = 2)
    private BigDecimal pesoDesteteKg;
    @NotNull
    private Integer edadMeses;
    @Positive
    private Long loteDestinoId;
    private String observaciones;
}
