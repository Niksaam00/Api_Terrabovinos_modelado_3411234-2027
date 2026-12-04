package com.terrabovino.backend.model;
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
@Entity @Table(name="sesiones_activas") @Getter @Setter @NoArgsConstructor
public class SesionActiva {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "id")
    private Long id;
    @Column(name = "usuario_id", nullable = false)
    private Long usuarioId;
    @Column(name = "ip_origen", nullable = false, length = 45)
    private String ipOrigen;
    @Column(name = "dispositivo_navegador", nullable = false, length = 255)
    private String dispositivoNavegador;
    @Column(name = "fecha_inicio_sesion", nullable = false, insertable = false, updatable = false)
    private LocalDateTime fechaInicioSesion;
    @Column(name = "ultima_actividad", nullable = false, insertable = false, updatable = false)
    private LocalDateTime ultimaActividad;
    @JdbcTypeCode(SqlTypes.ENUM) @Column(name = "estado_sesion", nullable = false, columnDefinition = "ENUM('Activa', 'Cerrada', 'Expirada')")
    private String estadoSesion;
}
