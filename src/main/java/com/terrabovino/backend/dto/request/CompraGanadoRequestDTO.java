package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
@Data
public class CompraGanadoRequestDTO {
    @NotNull
    @Positive
    private Long proveedorId;
    @NotNull
    private LocalDate fechaCompra;
    @NotNull
    private Integer cantidadCabezas;
    @NotNull
    @Digits(integer = 8, fraction = 2)
    private BigDecimal pesoTotalKg;
    @NotNull
    @Digits(integer = 8, fraction = 2)
    private BigDecimal precioPorKg;
    @NotNull
    @Digits(integer = 10, fraction = 2)
    private BigDecimal valorTotal;
    @NotBlank
    @Size(max = 50)
    private String guiaSanitariaIca;
    @Positive
    private Long compradorId;
}
