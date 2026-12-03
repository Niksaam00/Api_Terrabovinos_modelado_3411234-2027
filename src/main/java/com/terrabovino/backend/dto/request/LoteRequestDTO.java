package com.terrabovino.backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LoteRequestDTO {
    @NotNull(message = "El ID de la finca es obligatorio")
    private Long fincaId;

    @NotBlank(message = "El nombre del lote es obligatorio")
    private String nombre;

    @NotBlank(message = "El código del lote es obligatorio")
    private String codigoLote;

    @NotBlank(message = "La categoría es obligatoria")
    private String categoria;

    private String observaciones;
}
