package com.terrabovino.backend.dto.request;
import java.time.LocalDateTime;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class EventoCalendarioRequestDTO {
    @NotNull @Positive
    private Long fincaId;
    @NotNull @Size(max = 50)
    private String tipoEvento;
    @NotNull @Size(max = 100)
    private String titulo;
    @NotNull
    private LocalDateTime fechaEvento;
    @Positive
    private Long bovinoId;
    @Positive
    private Long loteId;
    @Positive
    private Long responsableId;
    @NotNull @Size(max = 20)
    private String estadoRecordatorio;
}
