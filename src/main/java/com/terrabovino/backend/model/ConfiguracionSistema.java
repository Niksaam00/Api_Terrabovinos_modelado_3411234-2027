package com.terrabovino.backend.model;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity @Table(name="configuracion_sistema") @Getter @Setter @NoArgsConstructor
public class ConfiguracionSistema {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "id")
    private Long id;
    @Column(name = "finca_id", nullable = false)
    private Long fincaId;
    @Column(name = "nombre_sistema", nullable = false, length = 100)
    private String nombreSistema;
    @Column(name = "zona_horaria", nullable = false, length = 50)
    private String zonaHoraria;
    @Column(name = "moneda", nullable = false, length = 10)
    private String moneda;
    @Column(name = "unidad_peso", nullable = false, length = 10)
    private String unidadPeso;
    @Column(name = "unidad_leche", nullable = false, length = 10)
    private String unidadLeche;
    @Column(name = "unidad_area", nullable = false, length = 10)
    private String unidadArea;
    @Column(name = "dias_descanso_potrero", nullable = false)
    private Integer diasDescansoPotrero;
    @Column(name = "dias_gestacion_esperada", nullable = false)
    private Integer diasGestacionEsperada;
    @Column(name = "dias_alerta_vencimiento", nullable = false)
    private Integer diasAlertaVencimiento;
    @Column(name = "minutos_inactividad_sesion", nullable = false)
    private Integer minutosInactividadSesion;
    @Column(name = "alerta_retiro_medicamento", nullable = false)
    private Boolean alertaRetiroMedicamento;
    @Column(name = "copias_seguridad_auto", nullable = false)
    private Boolean copiasSeguridadAuto;
    @Column(name = "updated_at", insertable = false, updatable = false)
    private LocalDateTime updatedAt;
}
