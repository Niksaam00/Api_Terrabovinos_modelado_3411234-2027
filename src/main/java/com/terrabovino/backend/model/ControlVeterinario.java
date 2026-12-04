package com.terrabovino.backend.model;

import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Entity
@Table(name = "controles_veterinarios")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ControlVeterinario {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bovino_id", nullable = false)
    private Bovino bovino;
    @Column(name = "fecha_control", nullable = false)
    private LocalDate fechaControl;
    @Column(name = "tipo_control", nullable = false, length = 50)
    private String tipoControl;
    @Column(name = "hallazgos_clinicos", nullable = false, columnDefinition = "TEXT")
    private String hallazgosClinicos;
    @Column(name = "recomendaciones", nullable = true, columnDefinition = "TEXT")
    private String recomendaciones;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "veterinario_id", nullable = true)
    private Usuario veterinario;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); }
}
