package com.terrabovino.backend.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "actividades")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Actividad {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "finca_id", nullable = false)
	private Finca finca;

	@Column(name = "codigo_identificador", nullable = false, unique = true, length = 30)
	private String codigoIdentificador;

	@Column(nullable = false, length = 100)
	private String titulo;

	@Column(nullable = false, length = 50)
	private String categoria;

	@JdbcTypeCode(SqlTypes.ENUM)
	@Column(nullable = false, columnDefinition = "ENUM('Baja','Media','Alta','Urgente')")
	private String prioridad;

	@Column(name = "fecha_programada", nullable = false)
	private LocalDate fechaProgramada;

	@Column(name = "hora_inicio")
	private LocalTime horaInicio;

	@Column(name = "hora_fin")
	private LocalTime horaFin;

	@Column(length = 100)
	private String ubicacion;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "potrero_id")
	private Potrero potrero;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "lote_id")
	private Lote lote;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "responsable_id")
	private Usuario responsable;

	@JdbcTypeCode(SqlTypes.ENUM)
	@Column(nullable = false, columnDefinition = "ENUM('Pendiente','En Proceso','Completada','Cancelada')")
	private String estado;

	@Column(columnDefinition = "TEXT")
	private String observaciones;

	@Column(name = "fecha_completada")
	private LocalDateTime fechaCompletada;

	@Column(name = "created_at", updatable = false)
	private LocalDateTime createdAt;
}