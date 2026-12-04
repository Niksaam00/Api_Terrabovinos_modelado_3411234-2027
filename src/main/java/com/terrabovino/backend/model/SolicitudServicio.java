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
@Entity @Table(name="solicitudes_servicio") @Getter @Setter @NoArgsConstructor
public class SolicitudServicio {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "id")
    private Long id;
    @Column(name = "finca_id", nullable = false)
    private Long fincaId;
    @Column(name = "servicio_id", nullable = false)
    private Long servicioId;
    @Column(name = "lote_id")
    private Long loteId;
    @JdbcTypeCode(SqlTypes.ENUM) @Column(name = "prioridad", nullable = false, columnDefinition = "ENUM('Baja', 'Normal', 'Alta', 'Urgente')")
    private String prioridad;
    @Column(name = "fecha_solicitada", nullable = false)
    private LocalDate fechaSolicitada;
    @Column(name = "franja_horaria", nullable = false, length = 50)
    private String franjaHoraria;
    @Column(name = "profesional_asignado_id")
    private Long profesionalAsignadoId;
    @JdbcTypeCode(SqlTypes.ENUM) @Column(name = "estado_solicitud", nullable = false, columnDefinition = "ENUM('Solicitada', 'Asignada', 'En Proceso', 'Finalizada', 'Cancelada')")
    private String estadoSolicitud;
    @Column(name = "notas", columnDefinition = "TEXT")
    private String notas;
    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}
