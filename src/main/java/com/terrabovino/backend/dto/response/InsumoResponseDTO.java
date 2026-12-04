package com.terrabovino.backend.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class InsumoResponseDTO {
    private Long id;
    private Long fincaId;
    private String codigoInsumo;
    private String nombre;
    private String categoria;
    private String unidadMedida;
    private BigDecimal stockActual;
    private BigDecimal stockMinimo;
    private BigDecimal precioUnitario;
    private LocalDate fechaVencimiento;
    private String loteFabricante;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
