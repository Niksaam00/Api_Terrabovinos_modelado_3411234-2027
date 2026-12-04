package com.terrabovino.backend.model;
import java.math.BigDecimal;
import java.time.LocalDate;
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
@Entity @Table(name="costos_veterinarios") @Getter @Setter @NoArgsConstructor
public class CostoVeterinario {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "id")
    private Long id;
    @Column(name = "finca_id", nullable = false)
    private Long fincaId;
    @Column(name = "bovino_id")
    private Long bovinoId;
    @Column(name = "concepto_servicio", nullable = false, length = 150)
    private String conceptoServicio;
    @Column(name = "veterinario_id")
    private Long veterinarioId;
    @Column(name = "fecha_servicio", nullable = false)
    private LocalDate fechaServicio;
    @Column(name = "costo_total", nullable = false, precision = 10, scale = 2)
    private BigDecimal costoTotal;
    @Column(name = "factura_numero", length = 50)
    private String facturaNumero;
    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}
