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
public class VentaProductoRequestDTO {
    @NotNull @Positive
    private Long clienteId;
    @NotNull @Size(max = 100)
    private String producto;
    @NotNull
    private LocalDate fechaVenta;
    @NotNull @Digits(integer = 8, fraction = 2)
    private BigDecimal cantidad;
    @NotNull @Size(max = 20)
    private String unidadMedida;
    @NotNull @Digits(integer = 8, fraction = 2)
    private BigDecimal precioUnitario;
    @NotNull @Digits(integer = 10, fraction = 2)
    private BigDecimal totalFacturado;
    @NotNull @Pattern(regexp = "Pagado|Pendiente")
    private String estadoPago;
}
