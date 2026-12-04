package com.terrabovino.backend.dto.request;
import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class MaquinariaEquipoRequestDTO {
    @NotNull @Positive
    private Long fincaId;
    @NotNull @Size(max = 100)
    private String nombreEquipo;
    @NotNull @Size(max = 100)
    private String marcaModelo;
    @Size(max = 50)
    private String numeroSerie;
    @NotNull
    private LocalDate fechaAdquisicion;
    @NotNull @Pattern(regexp = "Operativo|En Mantenimiento|Fuera de Servicio")
    private String estadoOperativo;
}
