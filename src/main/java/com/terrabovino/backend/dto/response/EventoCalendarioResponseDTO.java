package com.terrabovino.backend.dto.response;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class EventoCalendarioResponseDTO {
    private Long id;
    private Long fincaId;
    private String tipoEvento;
    private String titulo;
    private LocalDateTime fechaEvento;
    private Long bovinoId;
    private Long loteId;
    private Long responsableId;
    private String estadoRecordatorio;
    private LocalDateTime createdAt;
}
