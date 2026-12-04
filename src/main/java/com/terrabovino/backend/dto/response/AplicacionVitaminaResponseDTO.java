package com.terrabovino.backend.dto.response;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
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
