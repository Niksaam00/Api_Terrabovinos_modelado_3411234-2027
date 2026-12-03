package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
@Data
public class VentaGanadoRequestDTO {
    @NotNull
    @Positive
    private Long clienteId;
    @NotNull
    private LocalDate fechaSalida;
    @NotNull
    private Integer cantidadCabezas;
    @NotNull
    @Digits(integer = 8, fraction = 2)
    private BigDecimal pesoBasculaKg;
    @NotNull
    @Digits(integer = 8, fraction = 2)
    private BigDecimal precioPactadoKg;
    @NotNull
    @Digits(integer = 10, fraction = 2)
    private BigDecimal valorTotalLiquidado;
    @NotBlank
    @Size(max = 50)
    private String guiaSanitariaIca;
    @Pattern(regexp = "Pagado|Pendiente")
    private String estadoPago;
    @Positive
    private Long vendedorId;
}
