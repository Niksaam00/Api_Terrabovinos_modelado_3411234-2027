package com.terrabovino.backend.dto.response;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class SolicitudServicioResponseDTO {
    private Long id;
    private Long fincaId;
    private Long servicioId;
    private Long loteId;
    private String prioridad;
    private LocalDate fechaSolicitada;
    private String franjaHoraria;
    private Long profesionalAsignadoId;
    private String estadoSolicitud;
    private String notas;
    private LocalDateTime createdAt;
}
