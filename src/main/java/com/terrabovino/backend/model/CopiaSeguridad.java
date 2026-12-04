package com.terrabovino.backend.model;
import java.math.BigDecimal;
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
@Entity @Table(name="copias_seguridad") @Getter @Setter @NoArgsConstructor
public class CopiaSeguridad {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "id")
    private Long id;
    @Column(name = "nombre_archivo", nullable = false, length = 150)
    private String nombreArchivo;
    @Column(name = "tamano_mb", nullable = false, precision = 8, scale = 2)
    private BigDecimal tamanoMb;
    @Column(name = "fecha_generacion", nullable = false, insertable = false, updatable = false)
    private LocalDateTime fechaGeneracion;
    @JdbcTypeCode(SqlTypes.ENUM) @Column(name = "tipo_copia", nullable = false, columnDefinition = "ENUM('Automatica', 'Manual')")
    private String tipoCopia;
    @JdbcTypeCode(SqlTypes.ENUM) @Column(name = "estado", nullable = false, columnDefinition = "ENUM('Exitosa', 'Fallida', 'En Proceso')")
    private String estado;
    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}
