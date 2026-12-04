package com.terrabovino.backend.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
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
