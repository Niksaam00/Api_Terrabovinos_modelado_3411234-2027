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
@Entity @Table(name="centro_notificaciones") @Getter @Setter @NoArgsConstructor
public class Notificacion {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "id")
    private Long id;
    @Column(name = "usuario_id", nullable = false)
    private Long usuarioId;
    @Column(name = "titulo", nullable = false, length = 100)
    private String titulo;
    @Column(name = "mensaje", nullable = false, columnDefinition = "TEXT")
    private String mensaje;
    @JdbcTypeCode(SqlTypes.ENUM) @Column(name = "tipo_alerta", nullable = false, columnDefinition = "ENUM('Informativa', 'Advertencia', 'Critica', 'Exito')")
    private String tipoAlerta;
    @Column(name = "leida", nullable = false)
    private Boolean leida;
    @Column(name = "fecha_envio", nullable = false, insertable = false, updatable = false)
    private LocalDateTime fechaEnvio;
    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}
