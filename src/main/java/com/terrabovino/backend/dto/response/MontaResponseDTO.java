package com.terrabovino.backend.dto.response;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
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
