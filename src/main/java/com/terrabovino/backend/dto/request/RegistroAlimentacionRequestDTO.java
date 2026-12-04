package com.terrabovino.backend.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class RegistroAlimentacionRequestDTO {
    @NotNull
    @Positive
    private Long fincaId;
    @Positive
    private Long loteId;
    @Positive
    private Long potreroId;
    @NotNull
    @Positive
    private Long insumoId;
    @NotNull
    private LocalDate fechaSuministro;
    @NotNull
    @Digits(integer = 8, fraction = 2)
    private BigDecimal cantidadSuministrada;
    @NotNull
    @Size(max = 20)
    private String unidadMedida;
    @NotNull
    @Digits(integer = 8, fraction = 2)
    private BigDecimal costoTotal;
    @Positive
    private Long responsableId;
    private String observaciones;
}
