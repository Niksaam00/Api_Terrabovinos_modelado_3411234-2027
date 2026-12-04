package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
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
