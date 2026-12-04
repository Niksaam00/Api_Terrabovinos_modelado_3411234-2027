package com.terrabovino.backend.model;

import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Entity
@Table(name = "seguimiento_crecimiento")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class SeguimientoCrecimiento {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bovino_id", nullable = false)
    private Bovino bovino;
    @Column(name = "fecha_evaluacion", nullable = false)
    private LocalDate fechaEvaluacion;
    @Column(name = "altura_cruz_cm", nullable = false, precision = 5, scale = 2)
    private BigDecimal alturaCruzCm;
    @Column(name = "perimetro_toracico_cm", nullable = false, precision = 5, scale = 2)
    private BigDecimal perimetroToracicoCm;
    @Column(name = "peso_estimado_kg", nullable = false, precision = 6, scale = 2)
    private BigDecimal pesoEstimadoKg;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "evaluador_id", nullable = true)
    private Usuario evaluador;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); }
}
