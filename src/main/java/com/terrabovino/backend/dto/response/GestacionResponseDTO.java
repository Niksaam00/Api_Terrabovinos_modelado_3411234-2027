package com.terrabovino.backend.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class GestacionResponseDTO {
    private Long id;
    private Long hembraId;
    private LocalDate fechaConfirmacion;
    private String metodoDiagnostico;
    private Integer diasGestacionEstimados;
    private LocalDate fechaProbableParto;
    private Long veterinarioId;
    private String estadoGestacion;
    private LocalDateTime createdAt;
}
