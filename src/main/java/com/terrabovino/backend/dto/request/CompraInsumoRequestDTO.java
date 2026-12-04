package com.terrabovino.backend.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class CompraInsumoRequestDTO {
    @NotNull
    @Positive
    private Long proveedorId;
    @NotNull
    @Positive
    private Long insumoId;
    @NotNull
    private LocalDate fechaCompra;
    @NotNull
    @Digits(integer = 8, fraction = 2)
    private BigDecimal cantidad;
    @NotNull
    @Digits(integer = 8, fraction = 2)
    private BigDecimal precioUnitario;
    @NotNull
    @Digits(integer = 10, fraction = 2)
    private BigDecimal costoTotal;
    @NotNull
    @Size(max = 50)
    private String numeroFactura;
}
