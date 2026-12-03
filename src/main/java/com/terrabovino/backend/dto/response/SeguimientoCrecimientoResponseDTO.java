package com.terrabovino.backend.dto.response;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Data
public class SeguimientoCrecimientoResponseDTO {
    private Long id;
    private Long bovinoId;
    private LocalDate fechaEvaluacion;
    private BigDecimal alturaCruzCm;
    private BigDecimal perimetroToracicoCm;
    private BigDecimal pesoEstimadoKg;
    private Long evaluadorId;
    private LocalDateTime createdAt;
}
