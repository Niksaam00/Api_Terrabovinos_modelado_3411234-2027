package com.terrabovino.backend.dto.response;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Data
public class ControlVeterinarioResponseDTO {
    private Long id;
    private Long bovinoId;
    private LocalDate fechaControl;
    private String tipoControl;
    private String hallazgosClinicos;
    private String recomendaciones;
    private Long veterinarioId;
    private LocalDateTime createdAt;
}
