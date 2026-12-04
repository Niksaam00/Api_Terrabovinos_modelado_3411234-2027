package com.terrabovino.backend.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PotreroResponseDTO {
    private Long id;
    private Long fincaId;
    private String fincaNombre;
    private String nombre;
    private String codigoPotrero;
    private BigDecimal areaHectareas;
    private String tipoPasto;
    private Integer capacidadBovinos;
    private String estado;
    private String observaciones;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
