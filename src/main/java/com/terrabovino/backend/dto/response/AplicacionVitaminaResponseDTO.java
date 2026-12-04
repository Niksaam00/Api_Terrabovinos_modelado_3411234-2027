package com.terrabovino.backend.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class AplicacionVitaminaResponseDTO {
    private Long id;
    private Long bovinoId;
    private String productoVitamina;
    private BigDecimal dosisMl;
    private LocalDate fechaAplicacion;
    private Long responsableId;
    private LocalDateTime createdAt;
}
