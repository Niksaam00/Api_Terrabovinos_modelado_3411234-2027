package com.terrabovino.backend.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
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
