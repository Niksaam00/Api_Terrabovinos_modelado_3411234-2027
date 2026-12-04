package com.terrabovino.backend.dto.response;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Data
public class ConsumoAguaResponseDTO {
    private Long id;
    private Long fincaId;
    private Long potreroId;
    private Long loteId;
    private LocalDate fechaRegistro;
    private BigDecimal lecturaMedidorM3;
    private BigDecimal consumoDiarioLitros;
    private String calidadAgua;
    private String observaciones;
    private LocalDateTime createdAt;
}
