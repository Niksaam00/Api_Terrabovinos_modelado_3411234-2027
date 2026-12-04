package com.terrabovino.backend.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class CompraInsumoResponseDTO {
    private Long id;
    private Long proveedorId;
    private Long insumoId;
    private LocalDate fechaCompra;
    private BigDecimal cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal costoTotal;
    private String numeroFactura;
    private LocalDateTime createdAt;
}
