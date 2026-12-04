package com.terrabovino.backend.model;

import jakarta.persistence.*;
import java.time.*;
import java.math.BigDecimal;
import lombok.*;
@Entity
@Table(name = "cuarentena")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Cuarentena {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bovino_id", nullable = false)
    private Bovino bovino;
    @Column(name = "fecha_ingreso", nullable = false)
    private LocalDate fechaIngreso;
    @Column(name = "fecha_salida_prevista", nullable = false)
    private LocalDate fechaSalidaPrevista;
    @Column(name = "fecha_salida_real", nullable = true)
    private LocalDate fechaSalidaReal;
    @Column(name = "motivo_cuarentena", nullable = false, length = 150)
    private String motivoCuarentena;
    @Column(name = "estado_sanitario", nullable = false, length = 50)
    private String estadoSanitario;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "responsable_id", nullable = true)
    private Usuario responsable;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); }
}
