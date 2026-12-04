package com.terrabovino.backend.dto.response;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class NotificacionResponseDTO {
    private Long id;
    private Long usuarioId;
    private String titulo;
    private String mensaje;
    private String tipoAlerta;
    private Boolean leida;
    private LocalDateTime fechaEnvio;
    private LocalDateTime createdAt;
}
