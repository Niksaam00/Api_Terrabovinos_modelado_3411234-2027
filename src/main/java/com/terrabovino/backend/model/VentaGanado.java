package com.terrabovino.backend.model;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Entity
@Table(name = "ventas_ganado")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class VentaGanado {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "cliente_id", nullable = false)
    private Long clienteId;
    @Column(name = "fecha_salida", nullable = false)
    private LocalDate fechaSalida;
    @Column(name = "cantidad_cabezas", nullable = false)
    private Integer cantidadCabezas;
    @Column(name = "peso_bascula_kg", nullable = false, precision = 10, scale = 2)
    private BigDecimal pesoBasculaKg;
    @Column(name = "precio_pactado_kg", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioPactadoKg;
    @Column(name = "valor_total_liquidado", nullable = false, precision = 12, scale = 2)
    private BigDecimal valorTotalLiquidado;
    @Column(name = "guia_sanitaria_ica", nullable = false, length = 50)
    private String guiaSanitariaIca;
    @JdbcTypeCode(SqlTypes.ENUM)
    @Column(name = "estado_pago", nullable = false, columnDefinition = "ENUM('Pagado', 'Pendiente')")
    private String estadoPago;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vendedor_id", nullable = true)
    private Usuario vendedor;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); }
}
