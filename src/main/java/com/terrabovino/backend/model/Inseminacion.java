package com.terrabovino.backend.model;

import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Entity
@Table(name = "inseminaciones")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Inseminacion {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hembra_id", nullable = false)
    private Bovino hembra;
    @Column(name = "codigo_pajilla_toro", nullable = false, length = 50)
    private String codigoPajillaToro;
    @Column(name = "raza_toro", nullable = false, length = 50)
    private String razaToro;
    @Column(name = "fecha_inseminacion", nullable = false)
    private LocalDate fechaInseminacion;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tecnico_inseminador_id", nullable = true)
    private Usuario tecnicoInseminador;
    @Column(name = "observaciones", nullable = true, columnDefinition = "TEXT")
    private String observaciones;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); }
}
