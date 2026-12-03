package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
@Data
public class TratamientoMedicoRequestDTO {
    @NotNull
    @Positive
    private Long bovinoId;
    @NotBlank
    @Size(max = 150)
    private String diagnostico;
    @Positive
    private Long insumoMedicamentoId;
    @NotBlank
    @Size(max = 50)
    private String dosis;
    @NotNull
    private Integer duracionDias;
    @NotNull
    private LocalDate fechaInicio;
    private Integer diasRetiroLeche;
    private Integer diasRetiroCarne;
    @Positive
    private Long veterinarioId;
    private String observaciones;
}
