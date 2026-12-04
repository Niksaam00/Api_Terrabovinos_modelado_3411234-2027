package com.terrabovino.backend.dto.response;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Data
public class ClienteResponseDTO {
    private Long id;
    private String nombreRazonSocial;
    private String nitCedula;
    private String telefono;
    private String correo;
    private String direccion;
    private String municipio;
    private String tipoCliente;
    private LocalDateTime createdAt;
}
