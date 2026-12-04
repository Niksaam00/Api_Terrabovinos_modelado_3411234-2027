package com.terrabovino.backend.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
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
