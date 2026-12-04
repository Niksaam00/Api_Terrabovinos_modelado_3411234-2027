package com.terrabovino.backend.dto.response;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class CostoVeterinarioResponseDTO {
    private Long id;
    private Long fincaId;
    private Long bovinoId;
    private String conceptoServicio;
    private Long veterinarioId;
    private LocalDate fechaServicio;
    private BigDecimal costoTotal;
    private String facturaNumero;
    private LocalDateTime createdAt;
}
