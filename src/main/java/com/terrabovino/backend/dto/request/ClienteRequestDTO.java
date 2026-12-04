package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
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
