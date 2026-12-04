package com.terrabovino.backend.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class MontaResponseDTO {
    private Long id;
    private Long hembraId;
    private Long toroId;
    private LocalDate fechaMonta;
    private String tipoMonta;
    private Long responsableId;
    private String observaciones;
    private LocalDateTime createdAt;
}
