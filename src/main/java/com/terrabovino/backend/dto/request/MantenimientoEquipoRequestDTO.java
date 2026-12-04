package com.terrabovino.backend.dto.request;
import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class MantenimientoEquipoRequestDTO {
    @NotNull @Positive
    private Long equipoId;
    @NotNull @Pattern(regexp = "Preventivo|Correctivo")
    private String tipoMantenimiento;
    @NotNull
    private LocalDate fechaMantenimiento;
    @NotNull
    private String descripcionTrabajo;
    @NotNull @Digits(integer = 8, fraction = 2)
    private BigDecimal costoMantenimiento;
    @NotNull @Size(max = 100)
    private String tecnicoResponsable;
}
