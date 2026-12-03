package com.terrabovino.backend.model;

import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Entity
@Table(name = "desparasitaciones")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Desparasitacion {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bovino_id", nullable = false)
    private Bovino bovino;
    @Column(name = "producto", nullable = false, length = 100)
    private String producto;
    @Column(name = "dosis_ml", nullable = false, precision = 5, scale = 2)
    private BigDecimal dosisMl;
    @Column(name = "via_administracion", nullable = false, length = 50)
    private String viaAdministracion;
    @Column(name = "fecha_aplicacion", nullable = false)
    private LocalDate fechaAplicacion;
    @Column(name = "proxima_fecha", nullable = true)
    private LocalDate proximaFecha;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "responsable_id", nullable = true)
    private Usuario responsable;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); }
}
