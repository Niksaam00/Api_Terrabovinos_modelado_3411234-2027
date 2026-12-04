package com.terrabovino.backend.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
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
