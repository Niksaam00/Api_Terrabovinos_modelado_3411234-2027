package com.terrabovino.backend.dto.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class PotreroRequestDTO {
    @NotNull(message = "El ID de la finca es obligatorio")
    private Long fincaId;

    @NotBlank(message = "El nombre del potrero es obligatorio")
    private String nombre;

    @NotBlank(message = "El código del potrero es obligatorio")
    private String codigoPotrero;

    @NotNull(message = "El área en hectáreas es obligatoria")
    @Positive(message = "El área debe ser un valor positivo")
    private BigDecimal areaHectareas;

    @NotBlank(message = "El tipo de pasto es obligatorio")
    private String tipoPasto;

    @NotNull(message = "La capacidad de bovinos es obligatoria")
    @Positive(message = "La capacidad debe ser mayor a cero")
    private Integer capacidadBovinos;

    private String estado;
    private String observaciones;
}
