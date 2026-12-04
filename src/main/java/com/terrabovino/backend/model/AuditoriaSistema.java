package com.terrabovino.backend.model;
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
@Entity @Table(name="auditoria_sistema") @Getter @Setter @NoArgsConstructor
public class AuditoriaSistema {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "id")
    private Long id;
    @Column(name = "usuario_id")
    private Long usuarioId;
    @Column(name = "fecha_hora", nullable = false, insertable = false, updatable = false)
    private LocalDateTime fechaHora;
    @Column(name = "evento", nullable = false, length = 100)
    private String evento;
    @Column(name = "modulo", nullable = false, length = 50)
    private String modulo;
    @Column(name = "origen_ip", length = 45)
    private String origenIp;
    @Column(name = "detalles", columnDefinition = "TEXT")
    private String detalles;
}
