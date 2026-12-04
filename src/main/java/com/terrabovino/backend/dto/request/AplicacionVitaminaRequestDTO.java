package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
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
