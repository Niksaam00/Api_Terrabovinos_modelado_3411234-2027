package com.terrabovino.backend.dto.response;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class MaquinariaEquipoResponseDTO {
    private Long id;
    private Long fincaId;
    private String nombreEquipo;
    private String marcaModelo;
    private String numeroSerie;
    private LocalDate fechaAdquisicion;
    private String estadoOperativo;
    private LocalDateTime createdAt;
}
