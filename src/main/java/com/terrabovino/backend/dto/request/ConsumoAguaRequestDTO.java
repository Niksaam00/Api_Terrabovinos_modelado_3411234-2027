package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
@Data
public class ConsumoAguaRequestDTO {
    @NotNull
    @Positive
    private Long fincaId;
    @Positive
    private Long potreroId;
    @Positive
    private Long loteId;
    @NotNull
    private LocalDate fechaRegistro;
    @NotNull
    @Digits(integer = 8, fraction = 2)
    private BigDecimal lecturaMedidorM3;
    @NotNull
    @Digits(integer = 8, fraction = 2)
    private BigDecimal consumoDiarioLitros;
    @Size(max = 50)
    private String calidadAgua;
    private String observaciones;
}
