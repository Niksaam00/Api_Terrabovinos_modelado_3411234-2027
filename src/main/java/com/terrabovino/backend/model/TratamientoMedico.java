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
@Table(name = "tratamientos_medicos")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class TratamientoMedico {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bovino_id", nullable = false)
    private Bovino bovino;
    @Column(name = "diagnostico", nullable = false, length = 150)
    private String diagnostico;
    @Column(name = "insumo_medicamento_id", nullable = true)
    private Long insumoMedicamentoId;
    @Column(name = "dosis", nullable = false, length = 50)
    private String dosis;
    @Column(name = "duracion_dias", nullable = false)
    private Integer duracionDias;
    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;
    @Column(name = "dias_retiro_leche", nullable = false)
    private Integer diasRetiroLeche;
    @Column(name = "dias_retiro_carne", nullable = false)
    private Integer diasRetiroCarne;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "veterinario_id", nullable = true)
    private Usuario veterinario;
    @Column(name = "observaciones", nullable = true, columnDefinition = "TEXT")
    private String observaciones;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); }
}
