package com.terrabovino.backend.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class CuarentenaResponseDTO {
    private Long id;
    private Long bovinoId;
    private LocalDate fechaIngreso;
    private LocalDate fechaSalidaPrevista;
    private LocalDate fechaSalidaReal;
    private String motivoCuarentena;
    private String estadoSanitario;
    private Long responsableId;
    private LocalDateTime createdAt;
}
