package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
@Data
public class ControlVeterinarioRequestDTO {
    @NotNull
    @Positive
    private Long bovinoId;
    @NotNull
    private LocalDate fechaControl;
    @NotBlank
    @Size(max = 50)
    private String tipoControl;
    @NotBlank
    private String hallazgosClinicos;
    private String recomendaciones;
    @Positive
    private Long veterinarioId;
}
