package com.terrabovino.backend.dto.response;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Data
public class VentaGanadoResponseDTO {
    private Long id;
    private Long clienteId;
    private LocalDate fechaSalida;
    private Integer cantidadCabezas;
    private BigDecimal pesoBasculaKg;
    private BigDecimal precioPactadoKg;
    private BigDecimal valorTotalLiquidado;
    private String guiaSanitariaIca;
    private String estadoPago;
    private Long vendedorId;
    private LocalDateTime createdAt;
}
