package com.terrabovino.backend.dto.response;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class OtroProductoResponseDTO {
    private Long id;
    private Long fincaId;
    private String productoNombre;
    private LocalDate fechaRecoleccion;
    private BigDecimal cantidad;
    private String unidadMedida;
    private String destinoUso;
    private String observaciones;
    private LocalDateTime createdAt;
}
