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
@Table(name = "destetes")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Destete {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bovino_id", nullable = false)
    private Bovino bovino;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "madre_id", nullable = true)
    private Bovino madre;
    @Column(name = "fecha_destete", nullable = false)
    private LocalDate fechaDestete;
    @Column(name = "peso_destete_kg", nullable = false, precision = 6, scale = 2)
    private BigDecimal pesoDesteteKg;
    @Column(name = "edad_meses", nullable = false)
    private Integer edadMeses;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lote_destino_id", nullable = true)
    private Lote loteDestino;
    @Column(name = "observaciones", nullable = true, columnDefinition = "TEXT")
    private String observaciones;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); }
}
