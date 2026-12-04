package com.terrabovino.backend.dto.response;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Data
public class RegistroIngresoResponseDTO {
    private Long id;
    private Long fincaId;
    private String concepto;
    private String categoria;
    private LocalDate fechaIngreso;
    private BigDecimal monto;
    private String metodoPago;
    private String referenciaComprobante;
    private String observaciones;
    private LocalDateTime createdAt;
}
