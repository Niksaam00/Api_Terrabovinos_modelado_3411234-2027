package com.terrabovino.backend.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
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
