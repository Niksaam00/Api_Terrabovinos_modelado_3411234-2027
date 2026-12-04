package com.terrabovino.backend.dto.request;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;
@Data
public class ConfiguracionSistemaRequestDTO {
    @NotNull @Positive
    private Long fincaId;
    @NotNull @Size(max = 100)
    private String nombreSistema;
    @NotNull @Size(max = 50)
    private String zonaHoraria;
    @NotNull @Size(max = 10)
    private String moneda;
    @NotNull @Size(max = 10)
    private String unidadPeso;
    @NotNull @Size(max = 10)
    private String unidadLeche;
    @NotNull @Size(max = 10)
    private String unidadArea;
    @NotNull
    private Integer diasDescansoPotrero;
    @NotNull
    private Integer diasGestacionEsperada;
    @NotNull
    private Integer diasAlertaVencimiento;
    @NotNull
    private Integer minutosInactividadSesion;
    @NotNull
    private Boolean alertaRetiroMedicamento;
    @NotNull
    private Boolean copiasSeguridadAuto;
}
