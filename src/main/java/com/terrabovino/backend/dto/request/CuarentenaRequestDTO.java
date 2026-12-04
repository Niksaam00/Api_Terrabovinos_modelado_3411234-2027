package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
@Data
public class CuarentenaRequestDTO {
    @NotNull
    @Positive
    private Long bovinoId;
    @NotNull
    private LocalDate fechaIngreso;
    @NotNull
    private LocalDate fechaSalidaPrevista;
    private LocalDate fechaSalidaReal;
    @NotNull
    @Size(max = 150)
    private String motivoCuarentena;
    @Size(max = 50)
    private String estadoSanitario;
    @Positive
    private Long responsableId;
}
