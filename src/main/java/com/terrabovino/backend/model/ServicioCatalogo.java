package com.terrabovino.backend.model;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity @Table(name="servicios_catalogo") @Getter @Setter @NoArgsConstructor
public class ServicioCatalogo {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "id")
    private Long id;
    @Column(name = "nombre_servicio", nullable = false, length = 100)
    private String nombreServicio;
    @Column(name = "categoria_area", nullable = false, length = 50)
    private String categoriaArea;
    @Column(name = "descripcion", columnDefinition = "TEXT")
    private String descripcion;
    @Column(name = "tarifa_estimada", precision = 10, scale = 2)
    private BigDecimal tarifaEstimada;
    @Column(name = "disponibilidad", nullable = false)
    private Boolean disponibilidad;
    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}
