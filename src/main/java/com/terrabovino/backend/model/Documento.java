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
@Entity @Table(name="gestion_documentos") @Getter @Setter @NoArgsConstructor
public class Documento {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "id")
    private Long id;
    @Column(name = "finca_id", nullable = false)
    private Long fincaId;
    @Column(name = "titulo_documento", nullable = false, length = 100)
    private String tituloDocumento;
    @Column(name = "categoria", nullable = false, length = 50)
    private String categoria;
    @Column(name = "archivo_url", nullable = false, length = 255)
    private String archivoUrl;
    @Column(name = "fecha_carga", nullable = false, insertable = false, updatable = false)
    private LocalDateTime fechaCarga;
    @Column(name = "subido_por_id")
    private Long subidoPorId;
}
