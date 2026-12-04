package com.terrabovino.backend.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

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
@Table(name = "produccion_carne")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ProduccionCarne {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bovino_id", nullable = false)
    private Bovino bovino;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lote_id", nullable = true)
    private Lote lote;
    @Column(name = "fecha_evaluacion", nullable = false)
    private LocalDate fechaEvaluacion;
    @Column(name = "peso_actual_kg", nullable = false, precision = 6, scale = 2)
    private BigDecimal pesoActualKg;
    @Column(name = "peso_objetivo_kg", nullable = false, precision = 6, scale = 2)
    private BigDecimal pesoObjetivoKg;
    @Column(name = "ganancia_media_diaria_g", nullable = false, precision = 6, scale = 2)
    private BigDecimal gananciaMediaDiariaG;
    @Column(name = "rendimiento_canal_estimado_pct", nullable = true, precision = 4, scale = 2)
    private BigDecimal rendimientoCanalEstimadoPct;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); }
}
