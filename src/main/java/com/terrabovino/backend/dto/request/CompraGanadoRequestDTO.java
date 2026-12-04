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
