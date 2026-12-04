package com.terrabovino.backend.dto.request;
import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class SolicitudServicioRequestDTO {
    @NotNull @Positive
    private Long fincaId;
    @NotNull @Positive
    private Long servicioId;
    @Positive
    private Long loteId;
    @NotNull @Pattern(regexp = "Baja|Normal|Alta|Urgente")
    private String prioridad;
    @NotNull
    private LocalDate fechaSolicitada;
    @NotNull @Size(max = 50)
    private String franjaHoraria;
    @Positive
    private Long profesionalAsignadoId;
    @NotNull @Pattern(regexp = "Solicitada|Asignada|En Proceso|Finalizada|Cancelada")
    private String estadoSolicitud;
    
    private String notas;
}
