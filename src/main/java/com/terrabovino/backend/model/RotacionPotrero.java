package com.terrabovino.backend.model;

import java.time.LocalDate;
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
@Table(name = "rotaciones_potrero")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class RotacionPotrero {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "potrero_id", nullable = false)
    private Potrero potrero;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lote_id", nullable = false)
    private Lote lote;
    @Column(name = "fecha_entrada", nullable = false)
    private LocalDate fechaEntrada;
    @Column(name = "fecha_salida_programada", nullable = false)
    private LocalDate fechaSalidaProgramada;
    @Column(name = "fecha_salida_real", nullable = true)
    private LocalDate fechaSalidaReal;
    @Column(name = "dias_ocupacion", nullable = true)
    private Integer diasOcupacion;
    @Column(name = "dias_descanso_requeridos", nullable = false)
    private Integer diasDescansoRequeridos;
    @Column(name = "estado_pasto_entrada", nullable = false, length = 50)
    private String estadoPastoEntrada;
    @Column(name = "estado_pasto_salida", nullable = true, length = 50)
    private String estadoPastoSalida;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "responsable_id", nullable = true)
    private Usuario responsable;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); }
}
