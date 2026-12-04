package com.terrabovino.backend.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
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
