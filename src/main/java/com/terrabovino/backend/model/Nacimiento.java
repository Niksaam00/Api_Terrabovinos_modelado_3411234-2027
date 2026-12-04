package com.terrabovino.backend.model;

import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;
import lombok.*;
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
    @Column(name = "sexo_cria", nullable = false, columnDefinition = "ENUM('Macho', 'Hembra')")
    private String sexoCria;
    @Column(name = "peso_nacimiento_kg", nullable = false, precision = 6, scale = 2)
    private BigDecimal pesoNacimientoKg;
    @Column(name = "vigor_cria", nullable = false, length = 50)
    private String vigorCria;
    @Column(name = "estado_cria", nullable = false, columnDefinition = "ENUM('Viviendo', 'Nacido Muerto', 'Fallecido Postparto')")
    private String estadoCria;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); }
}
