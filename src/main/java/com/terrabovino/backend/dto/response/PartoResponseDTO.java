package com.terrabovino.backend.dto.response;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Data
public class PartoResponseDTO {
    private Long id;
    private Long hembraId;
    private LocalDate fechaParto;
    private String tipoParto;
    private Integer numeroCrias;
    private String condicionMadre;
    private Boolean asistenciaVeterinaria;
    private String observaciones;
    private LocalDateTime createdAt;
}
