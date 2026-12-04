package com.terrabovino.backend.model;

import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;
import lombok.*;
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
