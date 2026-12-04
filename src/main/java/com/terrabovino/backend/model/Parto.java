package com.terrabovino.backend.model;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Entity
@Table(name = "partos")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Parto {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hembra_id", nullable = false)
    private Bovino hembra;
    @Column(name = "fecha_parto", nullable = false)
    private LocalDate fechaParto;
    @JdbcTypeCode(SqlTypes.ENUM)
    @Column(name = "tipo_parto", nullable = false, columnDefinition = "ENUM('Eutocico', 'Distocico', 'Cesarea')")
    private String tipoParto;
    @Column(name = "numero_crias", nullable = false)
    private Integer numeroCrias;
    @Column(name = "condicion_madre", nullable = false, length = 50)
    private String condicionMadre;
    @Column(name = "asistencia_veterinaria", nullable = false)
    private Boolean asistenciaVeterinaria;
    @Column(name = "observaciones", nullable = true, columnDefinition = "TEXT")
    private String observaciones;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); }
}
