package com.terrabovino.backend.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class NacimientoResponseDTO {
    private Long id;
    private Long partoId;
    private Long criaBovinoId;
    private String sexoCria;
    private BigDecimal pesoNacimientoKg;
    private String vigorCria;
    private String estadoCria;
    private LocalDateTime createdAt;
}
