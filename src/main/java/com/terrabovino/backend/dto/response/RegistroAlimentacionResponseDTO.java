package com.terrabovino.backend.dto.response;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Data
public class RegistroAlimentacionResponseDTO {
    private Long id;
    private Long fincaId;
    private Long loteId;
    private Long potreroId;
    private Long insumoId;
    private LocalDate fechaSuministro;
    private BigDecimal cantidadSuministrada;
    private String unidadMedida;
    private BigDecimal costoTotal;
    private Long responsableId;
    private String observaciones;
    private LocalDateTime createdAt;
}
