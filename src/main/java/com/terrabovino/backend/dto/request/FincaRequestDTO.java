package com.terrabovino.backend.dto.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class FincaRequestDTO {
    @NotBlank(message = "El nombre de la finca es obligatorio")
    private String nombre;

    @NotBlank(message = "El municipio es obligatorio")
    private String municipio;

    @NotNull(message = "El área en hectáreas es obligatoria")
    @Positive(message = "El área debe ser un valor positivo")
    private BigDecimal areaHectareas;

    @NotBlank(message = "El propósito es obligatorio")
    private String proposito;

    @NotBlank(message = "El nombre del responsable es obligatorio")
    private String responsable;

    private String estado;
}
