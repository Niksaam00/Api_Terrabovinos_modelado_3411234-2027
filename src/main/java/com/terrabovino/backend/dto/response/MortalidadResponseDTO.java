package com.terrabovino.backend.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class MortalidadResponseDTO {
    private Long id;
    private Long bovinoId;
    private LocalDate fechaMuerte;
    private String causaPrincipal;
    private String diagnosticoVeterinario;
    private String actaDisposicionUrl;
    private Long responsableId;
    private String observaciones;
    private LocalDateTime createdAt;
}
