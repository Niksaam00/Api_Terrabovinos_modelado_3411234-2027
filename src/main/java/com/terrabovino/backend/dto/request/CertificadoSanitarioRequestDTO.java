package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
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
