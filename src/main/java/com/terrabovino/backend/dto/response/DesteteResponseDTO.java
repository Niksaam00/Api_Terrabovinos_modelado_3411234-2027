package com.terrabovino.backend.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class DesteteResponseDTO {
    private Long id;
    private Long bovinoId;
    private Long madreId;
    private LocalDate fechaDestete;
    private BigDecimal pesoDesteteKg;
    private Integer edadMeses;
    private Long loteDestinoId;
    private String observaciones;
    private LocalDateTime createdAt;
}
