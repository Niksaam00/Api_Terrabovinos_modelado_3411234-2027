package com.terrabovino.backend.model;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity @Table(name="mantenimiento_equipos") @Getter @Setter @NoArgsConstructor
public class MantenimientoEquipo {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "id")
    private Long id;
    @Column(name = "equipo_id", nullable = false)
    private Long equipoId;
    @JdbcTypeCode(SqlTypes.ENUM) @Column(name = "tipo_mantenimiento", nullable = false, columnDefinition = "ENUM('Preventivo', 'Correctivo')")
    private String tipoMantenimiento;
    @Column(name = "fecha_mantenimiento", nullable = false)
    private LocalDate fechaMantenimiento;
    @Column(name = "descripcion_trabajo", nullable = false, columnDefinition = "TEXT")
    private String descripcionTrabajo;
    @Column(name = "costo_mantenimiento", nullable = false, precision = 10, scale = 2)
    private BigDecimal costoMantenimiento;
    @Column(name = "tecnico_responsable", nullable = false, length = 100)
    private String tecnicoResponsable;
    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}
