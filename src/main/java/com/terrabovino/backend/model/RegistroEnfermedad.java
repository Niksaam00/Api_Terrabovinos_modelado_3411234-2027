package com.terrabovino.backend.model;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Entity
@Table(name = "registro_enfermedades")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class RegistroEnfermedad {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bovino_id", nullable = false)
    private Bovino bovino;
    @Column(name = "enfermedad_nombre", nullable = false, length = 100)
    private String enfermedadNombre;
    @Column(name = "fecha_deteccion", nullable = false)
    private LocalDate fechaDeteccion;
    @JdbcTypeCode(SqlTypes.ENUM)
    @Column(name = "severidad", nullable = false, columnDefinition = "ENUM('Leve', 'Moderada', 'Grave', 'Critica')")
    private String severidad;
    @Column(name = "requiere_aislamiento", nullable = false)
    private Boolean requiereAislamiento;
    @Column(name = "signos_clinicos", nullable = false, columnDefinition = "TEXT")
    private String signosClinicos;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "reportado_por_id", nullable = true)
    private Usuario reportadoPor;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); }
}
