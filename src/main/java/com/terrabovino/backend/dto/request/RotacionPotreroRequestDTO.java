package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
@Data
public class RotacionPotreroRequestDTO {
    @NotNull
    @Positive
    private Long potreroId;
    @NotNull
    @Positive
    private Long loteId;
    @NotNull
    private LocalDate fechaEntrada;
    @NotNull
    private LocalDate fechaSalidaProgramada;
    private LocalDate fechaSalidaReal;
    private Integer diasOcupacion;
    private Integer diasDescansoRequeridos;
    @NotBlank
    @Size(max = 50)
    private String estadoPastoEntrada;
    @Size(max = 50)
    private String estadoPastoSalida;
    @Positive
    private Long responsableId;
}
