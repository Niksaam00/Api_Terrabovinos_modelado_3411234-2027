package com.terrabovino.backend.dto.response;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class DocumentoResponseDTO {
    private Long id;
    private Long fincaId;
    private String tituloDocumento;
    private String categoria;
    private String archivoUrl;
    private LocalDateTime fechaCarga;
    private Long subidoPorId;
}
