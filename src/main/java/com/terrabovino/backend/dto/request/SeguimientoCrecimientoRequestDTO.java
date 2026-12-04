package com.terrabovino.backend.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
@Data
public class SeguimientoCrecimientoRequestDTO {
    @NotNull
    @Positive
    private Long bovinoId;
    @NotNull
    private LocalDate fechaEvaluacion;
    @NotNull
    @Digits(integer = 3, fraction = 2)
    private BigDecimal alturaCruzCm;
    @NotNull
    @Digits(integer = 3, fraction = 2)
    private BigDecimal perimetroToracicoCm;
    @NotNull
    @Digits(integer = 4, fraction = 2)
    private BigDecimal pesoEstimadoKg;
    @Positive
    private Long evaluadorId;
}
