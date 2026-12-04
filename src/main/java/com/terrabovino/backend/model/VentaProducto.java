package com.terrabovino.backend.model;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity @Table(name="ventas_productos") @Getter @Setter @NoArgsConstructor
public class VentaProducto {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "id")
    private Long id;
    @Column(name = "cliente_id", nullable = false)
    private Long clienteId;
    @Column(name = "producto", nullable = false, length = 100)
    private String producto;
    @Column(name = "fecha_venta", nullable = false)
    private LocalDate fechaVenta;
    @Column(name = "cantidad", nullable = false, precision = 10, scale = 2)
    private BigDecimal cantidad;
    @Column(name = "unidad_medida", nullable = false, length = 20)
    private String unidadMedida;
    @Column(name = "precio_unitario", nullable = false, precision = 10, scale = 2)
    private BigDecimal precioUnitario;
    @Column(name = "total_facturado", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalFacturado;
    @JdbcTypeCode(SqlTypes.ENUM) @Column(name = "estado_pago", nullable = false, columnDefinition = "ENUM('Pagado', 'Pendiente')")
    private String estadoPago;
    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}
