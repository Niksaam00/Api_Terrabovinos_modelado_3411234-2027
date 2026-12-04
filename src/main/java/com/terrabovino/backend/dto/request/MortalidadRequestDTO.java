package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
@Data
public class MortalidadRequestDTO {
    @NotNull
    @Positive
    private Long bovinoId;
    @NotNull
    private LocalDate fechaMuerte;
    @NotBlank
    @Size(max = 100)
    private String causaPrincipal;
    private String diagnosticoVeterinario;
    @Size(max = 255)
    private String actaDisposicionUrl;
    @Positive
    private Long responsableId;
    private String observaciones;
}
