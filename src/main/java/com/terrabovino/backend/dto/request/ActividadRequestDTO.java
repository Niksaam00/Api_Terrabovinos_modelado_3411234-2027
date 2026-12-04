package com.terrabovino.backend.dto.request;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ActividadRequestDTO {
    @NotNull(message = "El ID de la finca es obligatorio")
    private Long fincaId;

    @NotBlank(message = "El código identificador es obligatorio")
    private String codigoIdentificador;

    @NotBlank(message = "El título es obligatorio")
    private String titulo;

    @NotBlank(message = "La categoría es obligatoria")
    private String categoria;

    private String prioridad;

    @NotNull(message = "La fecha programada es obligatoria")
    private LocalDate fechaProgramada;

    private LocalTime horaInicio;
    private LocalTime horaFin;
    private String ubicacion;
    private Long potreroId;
    private Long loteId;
    private Long responsableId;
    private String estado;
    private String observaciones;
}
