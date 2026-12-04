package com.terrabovino.backend.dto.request;
import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
@Data
public class CondicionClimaticaRequestDTO {
    @NotNull @Positive
    private Long fincaId;
    @NotNull
    private LocalDate fechaRegistro;
    @NotNull @Digits(integer = 3, fraction = 1)
    private BigDecimal temperaturaC;
    @NotNull @Digits(integer = 4, fraction = 1)
    private BigDecimal precipitacionMm;
    @Digits(integer = 3, fraction = 1)
    private BigDecimal humedadRelativaPct;
    @Digits(integer = 3, fraction = 1)
    private BigDecimal velocidadVientoKmh;
    
    private String observaciones;
}
