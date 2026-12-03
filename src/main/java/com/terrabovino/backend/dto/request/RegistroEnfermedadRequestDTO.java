package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
@Data
public class RegistroEnfermedadRequestDTO {
    @NotNull
    @Positive
    private Long bovinoId;
    @NotBlank
    @Size(max = 100)
    private String enfermedadNombre;
    @NotNull
    private LocalDate fechaDeteccion;
    @Pattern(regexp = "Leve|Moderada|Grave|Critica")
    private String severidad;
    private Boolean requiereAislamiento;
    @NotBlank
    private String signosClinicos;
    @Positive
    private Long reportadoPorId;
}
