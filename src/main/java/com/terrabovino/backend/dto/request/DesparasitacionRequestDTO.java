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
