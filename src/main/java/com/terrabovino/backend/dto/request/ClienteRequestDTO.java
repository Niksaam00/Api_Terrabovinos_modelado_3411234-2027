package com.terrabovino.backend.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class ClienteRequestDTO {
    @NotNull
    @Size(max = 150)
    private String nombreRazonSocial;
    @NotNull
    @Size(max = 30)
    private String nitCedula;
    @Size(max = 20)
    private String telefono;
    @Size(max = 100)
    private String correo;
    @Size(max = 150)
    private String direccion;
    @NotNull
    @Size(max = 100)
    private String municipio;
    @NotNull
    @Pattern(regexp = "Frigorifico|Ganadero|Particular|Empresa")
    private String tipoCliente;
}
