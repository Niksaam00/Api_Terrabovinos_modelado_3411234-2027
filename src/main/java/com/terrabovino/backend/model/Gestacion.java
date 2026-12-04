package com.terrabovino.backend.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@Table(name = "gestaciones")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Gestacion {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hembra_id", nullable = false)
    private Bovino hembra;
    @Column(name = "fecha_confirmacion", nullable = false)
    private LocalDate fechaConfirmacion;
    @JdbcTypeCode(SqlTypes.ENUM)
    @Column(name = "metodo_diagnostico", nullable = false, columnDefinition = "ENUM('Palpacion', 'Ecografia', 'Analisis Sanguineo')")
    private String metodoDiagnostico;
    @Column(name = "dias_gestacion_estimados", nullable = false)
    private Integer diasGestacionEstimados;
    @Column(name = "fecha_probable_parto", nullable = false)
    private LocalDate fechaProbableParto;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "veterinario_id", nullable = true)
    private Usuario veterinario;
    @JdbcTypeCode(SqlTypes.ENUM)
    @Column(name = "estado_gestacion", nullable = false, columnDefinition = "ENUM('En Curso', 'Parto Normal', 'Aborto', 'Interrumpida')")
    private String estadoGestacion;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); }
}
