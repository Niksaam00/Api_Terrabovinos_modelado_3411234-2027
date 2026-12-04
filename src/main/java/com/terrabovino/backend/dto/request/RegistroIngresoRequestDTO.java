package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
@Data
public class RegistroIngresoRequestDTO {
    @NotNull
    @Positive
    private Long fincaId;
    @NotNull
    @Size(max = 150)
    private String concepto;
    @NotNull
    @Pattern(regexp = "Venta Ganado|Venta Leche|Venta Productos|Servicios|Otros")
    private String categoria;
    @NotNull
    private LocalDate fechaIngreso;
    @NotNull
    @Digits(integer = 10, fraction = 2)
    private BigDecimal monto;
    @Size(max = 50)
    private String metodoPago;
    @Size(max = 50)
    private String referenciaComprobante;
    private String observaciones;
}
