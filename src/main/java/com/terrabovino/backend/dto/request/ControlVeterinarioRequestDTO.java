package com.terrabovino.backend.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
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
