package com.terrabovino.backend.dto.response;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class VentaProductoResponseDTO {
    private Long id;
    private Long clienteId;
    private String producto;
    private LocalDate fechaVenta;
    private BigDecimal cantidad;
    private String unidadMedida;
    private BigDecimal precioUnitario;
    private BigDecimal totalFacturado;
    private String estadoPago;
    private LocalDateTime createdAt;
}
