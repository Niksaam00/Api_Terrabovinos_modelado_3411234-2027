package com.terrabovino.backend.dto.request;
import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class OtroProductoRequestDTO {
    @NotNull @Positive
    private Long fincaId;
    @NotNull @Size(max = 100)
    private String productoNombre;
    @NotNull
    private LocalDate fechaRecoleccion;
    @NotNull @Digits(integer = 8, fraction = 2)
    private BigDecimal cantidad;
    @NotNull @Size(max = 20)
    private String unidadMedida;
    @NotNull @Size(max = 100)
    private String destinoUso;
    
    private String observaciones;
}
