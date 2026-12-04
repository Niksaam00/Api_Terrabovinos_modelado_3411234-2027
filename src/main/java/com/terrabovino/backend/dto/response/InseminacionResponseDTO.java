package com.terrabovino.backend.dto.response;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Data
public class InseminacionResponseDTO {
    private Long id;
    private Long hembraId;
    private String codigoPajillaToro;
    private String razaToro;
    private LocalDate fechaInseminacion;
    private Long tecnicoInseminadorId;
    private String observaciones;
    private LocalDateTime createdAt;
}
