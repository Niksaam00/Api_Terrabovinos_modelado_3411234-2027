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
@Entity @Table(name="permisos") @Getter @Setter @NoArgsConstructor
public class Permiso {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "id")
    private Long id;
    @Column(name = "modulo", nullable = false, length = 50)
    private String modulo;
    @Column(name = "clave", nullable = false, length = 50)
    private String clave;
    @Column(name = "accion", nullable = false, length = 50)
    private String accion;
    @Column(name = "descripcion", length = 255)
    private String descripcion;
    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}
