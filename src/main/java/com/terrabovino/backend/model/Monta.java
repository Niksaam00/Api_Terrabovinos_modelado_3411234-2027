package com.terrabovino.backend.model;

import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Entity
@Table(name = "montas")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Monta {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hembra_id", nullable = false)
    private Bovino hembra;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "toro_id", nullable = false)
    private Bovino toro;
    @Column(name = "fecha_monta", nullable = false)
    private LocalDate fechaMonta;
    @Column(name = "tipo_monta", nullable = false, columnDefinition = "ENUM('Directa', 'Controlada')")
    private String tipoMonta;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "responsable_id", nullable = true)
    private Usuario responsable;
    @Column(name = "observaciones", nullable = true, columnDefinition = "TEXT")
    private String observaciones;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); }
}
