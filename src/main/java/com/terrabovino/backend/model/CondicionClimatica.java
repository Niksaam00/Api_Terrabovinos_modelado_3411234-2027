package com.terrabovino.backend.model;
import java.math.BigDecimal;
import java.time.LocalDate;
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
@Entity @Table(name="condiciones_climaticas") @Getter @Setter @NoArgsConstructor
public class CondicionClimatica {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "id")
    private Long id;
    @Column(name = "finca_id", nullable = false)
    private Long fincaId;
    @Column(name = "fecha_registro", nullable = false)
    private LocalDate fechaRegistro;
    @Column(name = "temperatura_c", nullable = false, precision = 4, scale = 1)
    private BigDecimal temperaturaC;
    @Column(name = "precipitacion_mm", nullable = false, precision = 5, scale = 1)
    private BigDecimal precipitacionMm;
    @Column(name = "humedad_relativa_pct", precision = 4, scale = 1)
    private BigDecimal humedadRelativaPct;
    @Column(name = "velocidad_viento_kmh", precision = 4, scale = 1)
    private BigDecimal velocidadVientoKmh;
    @Column(name = "observaciones", columnDefinition = "TEXT")
    private String observaciones;
    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}
