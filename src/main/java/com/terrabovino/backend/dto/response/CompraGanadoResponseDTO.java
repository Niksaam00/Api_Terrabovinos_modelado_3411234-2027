package com.terrabovino.backend.dto.response;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Data
public class CompraGanadoResponseDTO {
    private Long id;
    private Long proveedorId;
    private LocalDate fechaCompra;
    private Integer cantidadCabezas;
    private BigDecimal pesoTotalKg;
    private BigDecimal precioPorKg;
    private BigDecimal valorTotal;
    private String guiaSanitariaIca;
    private Long compradorId;
    private LocalDateTime createdAt;
}
