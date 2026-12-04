package com.terrabovino.backend.dto.request;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class MovimientoGanadoRequestDTO {
    @NotNull
    @Positive
    private Long bovinoId;
    @NotBlank
    @Size(max = 50)
    private String tipoMovimiento;
    @Positive
    private Long potreroOrigenId;
    @Positive
    private Long potreroDestinoId;
    @Positive
    private Long loteOrigenId;
    @Positive
    private Long loteDestinoId;
    private LocalDateTime fechaMovimiento;
    @NotBlank
    @Size(max = 255)
    private String motivo;
    @Positive
    private Long responsableId;
}
