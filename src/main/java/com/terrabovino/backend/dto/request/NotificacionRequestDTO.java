package com.terrabovino.backend.dto.request;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class NotificacionRequestDTO {
    @NotNull @Positive
    private Long usuarioId;
    @NotNull @Size(max = 100)
    private String titulo;
    @NotNull
    private String mensaje;
    @NotNull @Pattern(regexp = "Informativa|Advertencia|Critica|Exito")
    private String tipoAlerta;
    @NotNull
    private Boolean leida;
}
