package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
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
