package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
@Data
public class ProduccionCarneRequestDTO {
    @NotNull
    @Positive
    private Long bovinoId;
    @Positive
    private Long loteId;
    @NotNull
    private LocalDate fechaEvaluacion;
    @NotNull
    @Digits(integer = 4, fraction = 2)
    private BigDecimal pesoActualKg;
    @NotNull
    @Digits(integer = 4, fraction = 2)
    private BigDecimal pesoObjetivoKg;
    @NotNull
    @Digits(integer = 4, fraction = 2)
    private BigDecimal gananciaMediaDiariaG;
    @Digits(integer = 2, fraction = 2)
    private BigDecimal rendimientoCanalEstimadoPct;
}
