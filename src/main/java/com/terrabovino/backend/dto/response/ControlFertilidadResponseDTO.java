package com.terrabovino.backend.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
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
