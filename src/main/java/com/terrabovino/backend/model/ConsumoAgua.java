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
@Table(name = "consumo_agua")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ConsumoAgua {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "finca_id", nullable = false)
    private Finca finca;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "potrero_id", nullable = true)
    private Potrero potrero;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lote_id", nullable = true)
    private Lote lote;
    @Column(name = "fecha_registro", nullable = false)
    private LocalDate fechaRegistro;
    @Column(name = "lectura_medidor_m3", nullable = false, precision = 10, scale = 2)
    private BigDecimal lecturaMedidorM3;
    @Column(name = "consumo_diario_litros", nullable = false, precision = 10, scale = 2)
    private BigDecimal consumoDiarioLitros;
    @Column(name = "calidad_agua", nullable = false, length = 50)
    private String calidadAgua;
    @Column(name = "observaciones", nullable = true, columnDefinition = "TEXT")
    private String observaciones;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); }
}
