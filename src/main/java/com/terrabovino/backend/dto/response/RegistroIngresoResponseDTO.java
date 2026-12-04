package com.terrabovino.backend.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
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
