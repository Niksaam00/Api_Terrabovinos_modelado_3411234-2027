package com.terrabovino.backend.dto.request;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class DocumentoRequestDTO {
    @NotNull @Positive
    private Long fincaId;
    @NotNull @Size(max = 100)
    private String tituloDocumento;
    @NotNull @Size(max = 50)
    private String categoria;
    @NotNull @Size(max = 255)
    private String archivoUrl;
    @Positive
    private Long subidoPorId;
}
