package com.terrabovino.backend.dto.response;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Data
public class MovimientoGanadoResponseDTO {
    private Long id;
    private Long bovinoId;
    private String tipoMovimiento;
    private Long potreroOrigenId;
    private Long potreroDestinoId;
    private Long loteOrigenId;
    private Long loteDestinoId;
    private LocalDateTime fechaMovimiento;
    private String motivo;
    private Long responsableId;
    private LocalDateTime createdAt;
}
