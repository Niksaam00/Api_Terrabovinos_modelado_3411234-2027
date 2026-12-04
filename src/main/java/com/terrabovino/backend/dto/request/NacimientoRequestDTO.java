package com.terrabovino.backend.dto.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class NacimientoRequestDTO {
    @NotNull
    @Positive
    private Long partoId;
    @NotNull
    @Positive
    private Long criaBovinoId;
    @NotNull
    @Pattern(regexp = "Macho|Hembra")
    private String sexoCria;
    @NotNull
    @Digits(integer = 4, fraction = 2)
    private BigDecimal pesoNacimientoKg;
    @Size(max = 50)
    private String vigorCria;
    @Pattern(regexp = "Viviendo|Nacido Muerto|Fallecido Postparto")
    private String estadoCria;
}
