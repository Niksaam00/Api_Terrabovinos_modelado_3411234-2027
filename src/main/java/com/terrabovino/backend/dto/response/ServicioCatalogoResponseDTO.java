package com.terrabovino.backend.dto.response;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class ServicioCatalogoResponseDTO {
    private Long id;
    private String nombreServicio;
    private String categoriaArea;
    private String descripcion;
    private BigDecimal tarifaEstimada;
    private Boolean disponibilidad;
    private LocalDateTime createdAt;
}
