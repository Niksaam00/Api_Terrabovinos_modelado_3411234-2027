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
@Table(name = "registro_gastos")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class RegistroGasto {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "finca_id", nullable = false)
    private Finca finca;
    @Column(name = "concepto", nullable = false, length = 150)
    private String concepto;
    @org.hibernate.annotations.JdbcTypeCode(org.hibernate.type.SqlTypes.ENUM)
    @Column(name = "categoria", nullable = false, columnDefinition = "ENUM('Alimentacion', 'Sanidad', 'Nomina', 'Mantenimiento', 'Servicios Publicos', 'Otros')")
    private String categoria;
    @Column(name = "fecha_gasto", nullable = false)
    private LocalDate fechaGasto;
    @Column(name = "monto", nullable = false, precision = 12, scale = 2)
    private BigDecimal monto;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "proveedor_id", nullable = true)
    private Proveedor proveedor;
    @Column(name = "metodo_pago", nullable = false, length = 50)
    private String metodoPago;
    @Column(name = "referencia_comprobante", nullable = true, length = 50)
    private String referenciaComprobante;
    @Column(name = "observaciones", nullable = true, columnDefinition = "TEXT")
    private String observaciones;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); }
}
