package com.terrabovino.backend.dto.response;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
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
