package com.terrabovino.backend.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProduccionLecheResponseDTO {
    private Long id;
    private Long bovinoId;
    private String bovinoNumeroArete;
    private String bovinoNombre;
    private LocalDate fechaOrdeno;
    private BigDecimal litrosManana;
    private BigDecimal litrosTarde;
    private BigDecimal litrosTotal;
    private BigDecimal grasaPorcentaje;
    private BigDecimal proteinaPorcentaje;
    private Integer conteoCelulasSomaticas;
    private Long responsableId;
    private String responsableNombre;
    private LocalDateTime createdAt;
}
