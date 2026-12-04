package com.terrabovino.backend.dto.response;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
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
