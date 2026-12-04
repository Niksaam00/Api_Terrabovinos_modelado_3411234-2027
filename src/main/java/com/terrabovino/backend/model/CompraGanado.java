package com.terrabovino.backend.model;

import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Entity
@Table(name = "compras_ganado")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class CompraGanado {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "proveedor_id", nullable = false)
    private Long proveedorId;
    @Column(name = "fecha_compra", nullable = false)
    private LocalDate fechaCompra;
    @Column(name = "cantidad_cabezas", nullable = false)
    private Integer cantidadCabezas;
    @Column(name = "peso_total_kg", nullable = false, precision = 10, scale = 2)
    private BigDecimal pesoTotalKg;
    @Column(name = "precio_por_kg", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioPorKg;
    @Column(name = "valor_total", nullable = false, precision = 12, scale = 2)
    private BigDecimal valorTotal;
    @Column(name = "guia_sanitaria_ica", nullable = false, length = 50)
    private String guiaSanitariaIca;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "comprador_id", nullable = true)
    private Usuario comprador;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); }
}
