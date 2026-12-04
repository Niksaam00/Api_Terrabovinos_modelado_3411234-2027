package com.terrabovino.backend.dto.request;

import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class ProduccionLecheRequestDTO {
    @NotNull(message = "El ID del bovino es obligatorio")
    private Long bovinoId;

    @NotNull(message = "La fecha de ordeño es obligatoria")
    private LocalDate fechaOrdeno;

    @NotNull(message = "Los litros de la mañana son obligatorios")
    @Positive(message = "Los litros de la mañana deben ser un valor positivo")
    private BigDecimal litrosManana;

    @NotNull(message = "Los litros de la tarde son obligatorios")
    @Positive(message = "Los litros de la tarde deben ser un valor positivo")
    private BigDecimal litrosTarde;

    private BigDecimal litrosTotal;
    private BigDecimal grasaPorcentaje;
    private BigDecimal proteinaPorcentaje;
    private Integer conteoCelulasSomaticas;
    private Long responsableId;
}
