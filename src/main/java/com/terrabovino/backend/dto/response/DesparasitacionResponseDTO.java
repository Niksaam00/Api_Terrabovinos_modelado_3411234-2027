package com.terrabovino.backend.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class DesparasitacionResponseDTO {
    private Long id;
    private Long bovinoId;
    private String producto;
    private BigDecimal dosisMl;
    private String viaAdministracion;
    private LocalDate fechaAplicacion;
    private LocalDate proximaFecha;
    private Long responsableId;
    private LocalDateTime createdAt;
}
