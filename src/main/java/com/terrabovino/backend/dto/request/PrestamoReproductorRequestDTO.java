package com.terrabovino.backend.dto.request;
import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class PrestamoReproductorRequestDTO {
    @NotNull @Positive
    private Long toroId;
    @NotNull @Pattern(regexp = "Alquiler Diario|Por Servicio|Convenio Cria")
    private String modalidadPrestamo;
    @NotNull
    private Integer numeroHembrasAprox;
    @NotNull
    private LocalDate fechaInicio;
    @NotNull
    private LocalDate fechaFin;
    @NotNull @Size(max = 50)
    private String guiaMovilizacion;
    
    private String condicionesAcordadas;
}
