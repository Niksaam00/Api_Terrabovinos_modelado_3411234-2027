package com.terrabovino.backend.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class TratamientoMedicoResponseDTO {
    private Long id;
    private Long bovinoId;
    private String diagnostico;
    private Long insumoMedicamentoId;
    private String dosis;
    private Integer duracionDias;
    private LocalDate fechaInicio;
    private Integer diasRetiroLeche;
    private Integer diasRetiroCarne;
    private Long veterinarioId;
    private String observaciones;
    private LocalDateTime createdAt;
}
