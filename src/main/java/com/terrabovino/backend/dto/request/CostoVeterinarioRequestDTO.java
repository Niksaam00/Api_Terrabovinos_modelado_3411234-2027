package com.terrabovino.backend.dto.request;
import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class CostoVeterinarioRequestDTO {
    @NotNull @Positive
    private Long fincaId;
    @Positive
    private Long bovinoId;
    @NotNull @Size(max = 150)
    private String conceptoServicio;
    @Positive
    private Long veterinarioId;
    @NotNull
    private LocalDate fechaServicio;
    @NotNull @Digits(integer = 8, fraction = 2)
    private BigDecimal costoTotal;
    @Size(max = 50)
    private String facturaNumero;
}
