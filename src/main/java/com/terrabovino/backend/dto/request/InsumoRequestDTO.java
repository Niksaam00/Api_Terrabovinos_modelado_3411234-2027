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
public class InsumoRequestDTO {
    @NotNull
    @Positive
    private Long fincaId;
    @NotNull
    @Size(max = 30)
    private String codigoInsumo;
    @NotNull
    @Size(max = 100)
    private String nombre;
    @NotNull
    @Pattern(regexp = "Alimentos|Medicamentos|Vitaminas|Suplementos|Equipos")
    private String categoria;
    @NotNull
    @Size(max = 20)
    private String unidadMedida;
    @Digits(integer = 8, fraction = 2)
    private BigDecimal stockActual;
    @Digits(integer = 8, fraction = 2)
    private BigDecimal stockMinimo;
    @Digits(integer = 8, fraction = 2)
    private BigDecimal precioUnitario;
    private LocalDate fechaVencimiento;
    @Size(max = 50)
    private String loteFabricante;
}
