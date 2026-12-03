package com.terrabovino.backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActividadResponseDTO {
    private Long id;
    private Long fincaId;
    private String fincaNombre;
    private String codigoIdentificador;
    private String titulo;
    private String categoria;
    private String prioridad;
    private LocalDate fechaProgramada;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private String ubicacion;
    private Long potreroId;
    private Long loteId;
    private Long responsableId;
    private String responsableNombre;
    private String estado;
    private String observaciones;
    private LocalDateTime fechaCompletada;
    private LocalDateTime createdAt;
}
