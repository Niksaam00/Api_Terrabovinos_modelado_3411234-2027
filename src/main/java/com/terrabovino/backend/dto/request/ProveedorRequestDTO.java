package com.terrabovino.backend.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class ProveedorRequestDTO {
    @NotNull
    @Size(max = 150)
    private String nombreEmpresa;
    @NotNull
    @Size(max = 30)
    private String nitCedula;
    @NotNull
    @Size(max = 100)
    private String contactoPrincipal;
    @NotNull
    @Size(max = 20)
    private String telefono;
    @Size(max = 100)
    private String correo;
    @Size(max = 150)
    private String direccion;
    @NotNull
    @Size(max = 100)
    private String tipoInsumosServicios;
}
