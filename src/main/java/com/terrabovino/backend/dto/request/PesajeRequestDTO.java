package com.terrabovino.backend.dto.request;
import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
public record PesajeRequestDTO(@NotNull Long bovinoId, @NotNull @PastOrPresent LocalDate fechaPesaje, @NotNull @DecimalMin("0.01") @Digits(integer=4,fraction=2) BigDecimal pesoKg, @DecimalMin("0.0") @Digits(integer=2,fraction=1) BigDecimal condicionCorporal, String observaciones) {}
