package com.terrabovino.backend.dto.response;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Data
public class ProduccionCarneResponseDTO {
    private Long id;
    private Long bovinoId;
    private Long loteId;
    private LocalDate fechaEvaluacion;
    private BigDecimal pesoActualKg;
    private BigDecimal pesoObjetivoKg;
    private BigDecimal gananciaMediaDiariaG;
    private BigDecimal rendimientoCanalEstimadoPct;
    private LocalDateTime createdAt;
}
