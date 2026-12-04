package com.terrabovino.backend.dto.response;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class CopiaSeguridadResponseDTO {
    private Long id;
    private String nombreArchivo;
    private BigDecimal tamanoMb;
    private LocalDateTime fechaGeneracion;
    private String tipoCopia;
    private String estado;
    private LocalDateTime createdAt;
}
