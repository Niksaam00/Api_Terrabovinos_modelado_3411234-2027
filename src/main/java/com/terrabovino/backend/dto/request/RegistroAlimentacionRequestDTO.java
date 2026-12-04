package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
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
