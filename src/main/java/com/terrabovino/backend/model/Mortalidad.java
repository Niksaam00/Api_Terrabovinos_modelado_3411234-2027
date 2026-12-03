package com.terrabovino.backend.model;

import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Entity
@Table(name = "mortalidad")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Mortalidad {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bovino_id", nullable = false)
    private Bovino bovino;
    @Column(name = "fecha_muerte", nullable = false)
    private LocalDate fechaMuerte;
    @Column(name = "causa_principal", nullable = false, length = 100)
    private String causaPrincipal;
    @Column(name = "diagnostico_veterinario", nullable = true, columnDefinition = "TEXT")
    private String diagnosticoVeterinario;
    @Column(name = "acta_disposicion_url", nullable = true, length = 255)
    private String actaDisposicionUrl;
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
