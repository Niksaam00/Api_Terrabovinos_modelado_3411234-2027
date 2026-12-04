package com.terrabovino.backend.dto.response;
import java.time.LocalDateTime;

import lombok.Data;
@Data
public class ConfiguracionSistemaResponseDTO {
    private Long id;
    private Long fincaId;
    private String nombreSistema;
    private String zonaHoraria;
    private String moneda;
    private String unidadPeso;
    private String unidadLeche;
    private String unidadArea;
    private Integer diasDescansoPotrero;
    private Integer diasGestacionEsperada;
    private Integer diasAlertaVencimiento;
    private Integer minutosInactividadSesion;
    private Boolean alertaRetiroMedicamento;
    private Boolean copiasSeguridadAuto;
    private LocalDateTime updatedAt;
}
