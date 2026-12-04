package com.terrabovino.backend.dto.request;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class PermisoRequestDTO {
    @NotNull @Size(max = 50)
    private String modulo;
    @NotNull @Size(max = 50)
    private String clave;
    @NotNull @Size(max = 50)
    private String accion;
    @Size(max = 255)
    private String descripcion;
}
