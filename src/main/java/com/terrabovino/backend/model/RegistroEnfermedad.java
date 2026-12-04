package com.terrabovino.backend.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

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
