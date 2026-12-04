package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
@Data
public class DesparasitacionRequestDTO {
    @NotNull
    @Positive
    private Long bovinoId;
    @NotBlank
    @Size(max = 100)
    private String producto;
    @NotNull
    @Digits(integer = 3, fraction = 2)
    private BigDecimal dosisMl;
    @NotBlank
    @Size(max = 50)
    private String viaAdministracion;
    @NotNull
    private LocalDate fechaAplicacion;
    private LocalDate proximaFecha;
    @Positive
    private Long responsableId;
}
