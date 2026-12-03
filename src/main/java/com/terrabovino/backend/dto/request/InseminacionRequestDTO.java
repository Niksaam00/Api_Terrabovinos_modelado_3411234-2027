package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
@Data
public class InseminacionRequestDTO {
    @NotNull
    @Positive
    private Long hembraId;
    @NotBlank
    @Size(max = 50)
    private String codigoPajillaToro;
    @NotBlank
    @Size(max = 50)
    private String razaToro;
    @NotNull
    private LocalDate fechaInseminacion;
    @Positive
    private Long tecnicoInseminadorId;
    private String observaciones;
}
