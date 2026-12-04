package com.terrabovino.backend.dto.response;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Data
public class ProveedorResponseDTO {
    private Long id;
    private String nombreEmpresa;
    private String nitCedula;
    private String contactoPrincipal;
    private String telefono;
    private String correo;
    private String direccion;
    private String tipoInsumosServicios;
    private LocalDateTime createdAt;
}
