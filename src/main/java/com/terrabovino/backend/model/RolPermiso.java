package com.terrabovino.backend.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity @Table(name="roles_permisos") @IdClass(RolPermisoId.class) @Getter @Setter @NoArgsConstructor
public class RolPermiso {
    @Id @Column(name = "rol_id", nullable = false)
    private Long rolId;
    @Id @Column(name = "permiso_id", nullable = false)
    private Long permisoId;
    @Column(name = "consultar", nullable = false)
    private Boolean consultar;
    @Column(name = "registrar", nullable = false)
    private Boolean registrar;
    @Column(name = "editar", nullable = false)
    private Boolean editar;
    @Column(name = "aprobar_exportar", nullable = false)
    private Boolean aprobarExportar;
}
