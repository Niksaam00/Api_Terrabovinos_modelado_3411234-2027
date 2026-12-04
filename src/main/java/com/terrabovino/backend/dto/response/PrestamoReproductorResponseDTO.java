package com.terrabovino.backend.dto.response;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class PrestamoReproductorResponseDTO {
    private Long id;
    private Long toroId;
    private String modalidadPrestamo;
    private Integer numeroHembrasAprox;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String guiaMovilizacion;
    private String condicionesAcordadas;
    private LocalDateTime createdAt;
}
