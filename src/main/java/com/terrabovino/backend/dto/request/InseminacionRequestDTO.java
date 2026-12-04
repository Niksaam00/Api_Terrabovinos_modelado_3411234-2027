package com.terrabovino.backend.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class InseminacionRequestDTO {
    @NotNull
    @Positive
    private Long hembraId;
    @NotBlank
    @Size(max = 50)
    private String codigoPajillaToro;
    @NotBlank
    @Size(max = 50)
    private String razaToro;
    @NotNull
    private LocalDate fechaInseminacion;
    @Positive
    private Long tecnicoInseminadorId;
    private String observaciones;
}
