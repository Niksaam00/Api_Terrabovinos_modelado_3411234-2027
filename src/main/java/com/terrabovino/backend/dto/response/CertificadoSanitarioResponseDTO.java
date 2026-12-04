package com.terrabovino.backend.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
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
