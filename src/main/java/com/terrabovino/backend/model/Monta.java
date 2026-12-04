package com.terrabovino.backend.model;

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
@Table(name = "montas")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Monta {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hembra_id", nullable = false)
    private Bovino hembra;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "toro_id", nullable = false)
    private Bovino toro;
    @Column(name = "fecha_monta", nullable = false)
    private LocalDate fechaMonta;
    @org.hibernate.annotations.JdbcTypeCode(org.hibernate.type.SqlTypes.ENUM)
    @Column(name = "tipo_monta", nullable = false, columnDefinition = "ENUM('Directa', 'Controlada')")
    private String tipoMonta;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "responsable_id", nullable = true)
    private Usuario responsable;
    @Column(name = "observaciones", nullable = true, columnDefinition = "TEXT")
    private String observaciones;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); }
}
