package com.terrabovino.backend.dto.response;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class PermisoResponseDTO {
    private Long id;
    private String modulo;
    private String clave;
    private String accion;
    private String descripcion;
    private LocalDateTime createdAt;
}
