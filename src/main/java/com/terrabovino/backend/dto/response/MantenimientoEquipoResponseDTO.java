package com.terrabovino.backend.dto.response;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class MantenimientoEquipoResponseDTO {
    private Long id;
    private Long equipoId;
    private String tipoMantenimiento;
    private LocalDate fechaMantenimiento;
    private String descripcionTrabajo;
    private BigDecimal costoMantenimiento;
    private String tecnicoResponsable;
    private LocalDateTime createdAt;
}
