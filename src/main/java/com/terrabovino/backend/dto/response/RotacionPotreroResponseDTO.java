package com.terrabovino.backend.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class RotacionPotreroResponseDTO {
    private Long id;
    private Long potreroId;
    private Long loteId;
    private LocalDate fechaEntrada;
    private LocalDate fechaSalidaProgramada;
    private LocalDate fechaSalidaReal;
    private Integer diasOcupacion;
    private Integer diasDescansoRequeridos;
    private String estadoPastoEntrada;
    private String estadoPastoSalida;
    private Long responsableId;
    private LocalDateTime createdAt;
}
