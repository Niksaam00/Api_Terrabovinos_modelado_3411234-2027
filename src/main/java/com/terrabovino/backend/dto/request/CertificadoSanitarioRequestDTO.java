package com.terrabovino.backend.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class CertificadoSanitarioRequestDTO {
    @NotNull
    @Positive
    private Long bovinoId;
    @NotNull
    @Size(max = 50)
    private String numeroCertificado;
    @Size(max = 100)
    private String entidadEmisora;
    @NotNull
    private LocalDate fechaEmision;
    @NotNull
    private LocalDate fechaVencimiento;
    @NotNull
    @Size(max = 100)
    private String finalidad;
}
