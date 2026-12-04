package com.terrabovino.backend.model;

import java.math.BigDecimal;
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
@Table(name = "nacimientos")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Nacimiento {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parto_id", nullable = false)
    private Parto parto;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cria_bovino_id", nullable = false, unique = true)
    private Bovino criaBovino;
    @org.hibernate.annotations.JdbcTypeCode(org.hibernate.type.SqlTypes.ENUM)
    @Column(name = "sexo_cria", nullable = false, columnDefinition = "ENUM('Macho', 'Hembra')")
    private String sexoCria;
    @Column(name = "peso_nacimiento_kg", nullable = false, precision = 6, scale = 2)
    private BigDecimal pesoNacimientoKg;
    @Column(name = "vigor_cria", nullable = false, length = 50)
    private String vigorCria;
    @org.hibernate.annotations.JdbcTypeCode(org.hibernate.type.SqlTypes.ENUM)
    @Column(name = "estado_cria", nullable = false, columnDefinition = "ENUM('Viviendo', 'Nacido Muerto', 'Fallecido Postparto')")
    private String estadoCria;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); }
}
