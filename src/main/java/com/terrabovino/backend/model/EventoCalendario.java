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
@Entity @Table(name="eventos_calendario") @Getter @Setter @NoArgsConstructor
public class EventoCalendario {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "id")
    private Long id;
    @Column(name = "finca_id", nullable = false)
    private Long fincaId;
    @Column(name = "tipo_evento", nullable = false, length = 50)
    private String tipoEvento;
    @Column(name = "titulo", nullable = false, length = 100)
    private String titulo;
    @Column(name = "fecha_evento", nullable = false)
    private LocalDateTime fechaEvento;
    @Column(name = "bovino_id")
    private Long bovinoId;
    @Column(name = "lote_id")
    private Long loteId;
    @Column(name = "responsable_id")
    private Long responsableId;
    @Column(name = "estado_recordatorio", nullable = false, length = 20)
    private String estadoRecordatorio;
    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;
}
