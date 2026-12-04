package com.terrabovino.backend.dto.response;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class CondicionClimaticaResponseDTO {
    private Long id;
    private Long fincaId;
    private LocalDate fechaRegistro;
    private BigDecimal temperaturaC;
    private BigDecimal precipitacionMm;
    private BigDecimal humedadRelativaPct;
    private BigDecimal velocidadVientoKmh;
    private String observaciones;
    private LocalDateTime createdAt;
}
