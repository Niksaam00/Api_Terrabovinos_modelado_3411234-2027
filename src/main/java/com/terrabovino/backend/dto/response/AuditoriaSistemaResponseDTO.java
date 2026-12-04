package com.terrabovino.backend.dto.response;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class AuditoriaSistemaResponseDTO {
    private Long id;
    private Long usuarioId;
    private LocalDateTime fechaHora;
    private String evento;
    private String modulo;
    private String origenIp;
    private String detalles;
}
