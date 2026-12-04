package com.terrabovino.backend.dto.request;

import java.time.*;
import java.math.BigDecimal;
import lombok.*;
import jakarta.validation.constraints.*;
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
