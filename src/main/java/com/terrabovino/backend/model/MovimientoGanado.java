package com.terrabovino.backend.model;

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
@Table(name = "movimientos_ganado")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class MovimientoGanado {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bovino_id", nullable = false)
    private Bovino bovino;
    @Column(name = "tipo_movimiento", nullable = false, length = 50)
    private String tipoMovimiento;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "potrero_origen_id", nullable = true)
    private Potrero potreroOrigen;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "potrero_destino_id", nullable = true)
    private Potrero potreroDestino;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lote_origen_id", nullable = true)
    private Lote loteOrigen;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "lote_destino_id", nullable = true)
    private Lote loteDestino;
    @Column(name = "fecha_movimiento", nullable = false)
    private LocalDateTime fechaMovimiento;
    @Column(name = "motivo", nullable = false, length = 255)
    private String motivo;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "responsable_id", nullable = true)
    private Usuario responsable;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); }
}
