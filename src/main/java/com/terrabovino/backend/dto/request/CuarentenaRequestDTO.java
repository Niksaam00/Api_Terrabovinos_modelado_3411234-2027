package com.terrabovino.backend.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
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
