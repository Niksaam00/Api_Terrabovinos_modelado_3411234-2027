package com.terrabovino.backend.dto.response;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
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
