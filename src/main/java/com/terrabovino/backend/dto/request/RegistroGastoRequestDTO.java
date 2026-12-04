package com.terrabovino.backend.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class RegistroGastoRequestDTO {
    @NotNull
    @Positive
    private Long fincaId;
    @NotNull
    @Size(max = 150)
    private String concepto;
    @NotNull
    @Pattern(regexp = "Alimentacion|Sanidad|Nomina|Mantenimiento|Servicios Publicos|Otros")
    private String categoria;
    @NotNull
    private LocalDate fechaGasto;
    @NotNull
    @Digits(integer = 10, fraction = 2)
    private BigDecimal monto;
    @Positive
    private Long proveedorId;
    @Size(max = 50)
    private String metodoPago;
    @Size(max = 50)
    private String referenciaComprobante;
    private String observaciones;
}
