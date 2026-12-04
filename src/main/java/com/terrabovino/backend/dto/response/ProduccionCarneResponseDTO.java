package com.terrabovino.backend.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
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
