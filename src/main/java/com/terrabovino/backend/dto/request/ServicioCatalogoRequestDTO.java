package com.terrabovino.backend.dto.request;
import java.math.BigDecimal;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class ServicioCatalogoRequestDTO {
    @NotNull @Size(max = 100)
    private String nombreServicio;
    @NotNull @Size(max = 50)
    private String categoriaArea;
    
    private String descripcion;
    @Digits(integer = 8, fraction = 2)
    private BigDecimal tarifaEstimada;
    @NotNull
    private Boolean disponibilidad;
}
