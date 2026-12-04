package com.terrabovino.backend.dto.request;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;
@Data
public class RolPermisoRequestDTO {
    @NotNull @Positive
    private Long rolId;
    @NotNull @Positive
    private Long permisoId;
    @NotNull
    private Boolean consultar;
    @NotNull
    private Boolean registrar;
    @NotNull
    private Boolean editar;
    @NotNull
    private Boolean aprobarExportar;
}
