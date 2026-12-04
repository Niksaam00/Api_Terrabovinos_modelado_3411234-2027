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
@Table(name = "analisis_laboratorio")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AnalisisLaboratorio {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "bovino_id", nullable = false)
    private Bovino bovino;
    @Column(name = "tipo_analisis", nullable = false, length = 100)
    private String tipoAnalisis;
    @Column(name = "fecha_muestreo", nullable = false)
    private LocalDate fechaMuestreo;
    @Column(name = "laboratorio_nombre", nullable = false, length = 100)
    private String laboratorioNombre;
    @Column(name = "resultado_diagnostico", nullable = false, columnDefinition = "TEXT")
    private String resultadoDiagnostico;
    @Column(name = "archivo_resultado_url", nullable = true, length = 255)
    private String archivoResultadoUrl;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); }
}
