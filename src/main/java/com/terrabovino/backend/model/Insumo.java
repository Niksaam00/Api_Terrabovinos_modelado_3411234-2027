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
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@Table(name = "insumos")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Insumo {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "finca_id", nullable = false)
    private Finca finca;
    @Column(name = "codigo_insumo", nullable = false, length = 30, unique = true)
    private String codigoInsumo;
    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;
    @org.hibernate.annotations.JdbcTypeCode(org.hibernate.type.SqlTypes.ENUM)
    @Column(name = "categoria", nullable = false, columnDefinition = "ENUM('Alimentos', 'Medicamentos', 'Vitaminas', 'Suplementos', 'Equipos')")
    private String categoria;
    @Column(name = "unidad_medida", nullable = false, length = 20)
    private String unidadMedida;
    @Column(name = "stock_actual", nullable = false, precision = 10, scale = 2)
    private BigDecimal stockActual;
    @Column(name = "stock_minimo", nullable = false, precision = 10, scale = 2)
    private BigDecimal stockMinimo;
    @Column(name = "precio_unitario", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUnitario;
    @Column(name = "fecha_vencimiento", nullable = true)
    private LocalDate fechaVencimiento;
    @Column(name = "lote_fabricante", nullable = true, length = 50)
    private String loteFabricante;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); if (updatedAt == null) updatedAt = LocalDateTime.now(); }
    @PreUpdate
    void actualizarFecha() { updatedAt = LocalDateTime.now(); }
}
