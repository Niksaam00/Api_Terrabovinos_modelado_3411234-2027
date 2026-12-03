package com.terrabovino.backend.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LoteResponseDTO {
    private Long id;
    private Long fincaId;
    private String fincaNombre;
    private String nombre;
    private String codigoLote;
    private String categoria;
    private String observaciones;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
