package com.terrabovino.backend.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class AplicacionVitaminaRequestDTO {
    @NotNull
    @Positive
    private Long bovinoId;
    @NotBlank
    @Size(max = 100)
    private String productoVitamina;
    @NotNull
    @Digits(integer = 3, fraction = 2)
    private BigDecimal dosisMl;
    @NotNull
    private LocalDate fechaAplicacion;
    @Positive
    private Long responsableId;
}
