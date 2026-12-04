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
public class FincaResponseDTO {
    private Long id;
    private String nombre;
    private String municipio;
    private BigDecimal areaHectareas;
    private String proposito;
    private String responsable;
    private String estado;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
