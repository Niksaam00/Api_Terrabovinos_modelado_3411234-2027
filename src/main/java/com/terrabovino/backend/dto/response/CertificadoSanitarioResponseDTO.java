package com.terrabovino.backend.dto.response;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Data
public class CertificadoSanitarioResponseDTO {
    private Long id;
    private Long bovinoId;
    private String numeroCertificado;
    private String entidadEmisora;
    private LocalDate fechaEmision;
    private LocalDate fechaVencimiento;
    private String finalidad;
    private LocalDateTime createdAt;
}
