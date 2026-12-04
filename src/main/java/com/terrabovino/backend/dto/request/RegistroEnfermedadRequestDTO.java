package com.terrabovino.backend.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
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
