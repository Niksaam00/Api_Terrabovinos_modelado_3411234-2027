package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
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
