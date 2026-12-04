package com.terrabovino.backend.dto.response;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Data
public class RegistroGastoResponseDTO {
    private Long id;
    private Long fincaId;
    private String concepto;
    private String categoria;
    private LocalDate fechaGasto;
    private BigDecimal monto;
    private Long proveedorId;
    private String metodoPago;
    private String referenciaComprobante;
    private String observaciones;
    private LocalDateTime createdAt;
}
