package com.terrabovino.backend.model;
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
@Entity @Table(name="maquinaria_equipos") @Getter @Setter @NoArgsConstructor
public class MaquinariaEquipo {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "id")
    private Long id;
    @Column(name = "finca_id", nullable = false)
    private Long fincaId;
    @Column(name = "nombre_equipo", nullable = false, length = 100)
    private String nombreEquipo;
    @Column(name = "marca_modelo", nullable = false, length = 100)
    private String marcaModelo;
    @Column(name = "numero_serie", length = 50)
    private String numeroSerie;
    @Column(name = "fecha_adquisicion", nullable = false)
    private LocalDate fechaAdquisicion;
    @JdbcTypeCode(SqlTypes.ENUM) @Column(name = "estado_operativo", nullable = false, columnDefinition = "ENUM('Operativo', 'En Mantenimiento', 'Fuera de Servicio')")
    private String estadoOperativo;
    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}
