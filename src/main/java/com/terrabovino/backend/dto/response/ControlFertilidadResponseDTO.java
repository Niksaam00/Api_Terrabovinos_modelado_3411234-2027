package com.terrabovino.backend.dto.response;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Data
public class ControlFertilidadResponseDTO {
    private Long id;
    private Long hembraId;
    private LocalDate fechaEvaluacion;
    private String condicionUterina;
    private String estadoOvario;
    private Boolean aptaReproduccion;
    private Long veterinarioId;
    private LocalDateTime createdAt;
}
