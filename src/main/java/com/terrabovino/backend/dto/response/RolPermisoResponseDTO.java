package com.terrabovino.backend.dto.response;
import lombok.Data;
@Data
public class RolPermisoResponseDTO {
    private Long rolId;
    private Long permisoId;
    private Boolean consultar;
    private Boolean registrar;
    private Boolean editar;
    private Boolean aprobarExportar;
}
