package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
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
