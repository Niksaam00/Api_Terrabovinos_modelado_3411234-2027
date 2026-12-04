package com.terrabovino.backend.model;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity @Table(name="prestamo_reproductores") @Getter @Setter @NoArgsConstructor
public class PrestamoReproductor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "id")
    private Long id;
    @Column(name = "toro_id", nullable = false)
    private Long toroId;
    @JdbcTypeCode(SqlTypes.ENUM) @Column(name = "modalidad_prestamo", nullable = false, columnDefinition = "ENUM('Alquiler Diario', 'Por Servicio', 'Convenio Cria')")
    private String modalidadPrestamo;
    @Column(name = "numero_hembras_aprox", nullable = false)
    private Integer numeroHembrasAprox;
    @Column(name = "fecha_inicio", nullable = false)
    private LocalDate fechaInicio;
    @Column(name = "fecha_fin", nullable = false)
    private LocalDate fechaFin;
    @Column(name = "guia_movilizacion", nullable = false, length = 50)
    private String guiaMovilizacion;
    @Column(name = "condiciones_acordadas", columnDefinition = "TEXT")
    private String condicionesAcordadas;
    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}
