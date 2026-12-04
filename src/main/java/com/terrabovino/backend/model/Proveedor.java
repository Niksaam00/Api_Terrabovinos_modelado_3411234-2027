package com.terrabovino.backend.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Entity
@Table(name = "proveedores")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Proveedor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "nombre_empresa", nullable = false, length = 150)
    private String nombreEmpresa;
    @Column(name = "nit_cedula", nullable = false, length = 30, unique = true)
    private String nitCedula;
    @Column(name = "contacto_principal", nullable = false, length = 100)
    private String contactoPrincipal;
    @Column(name = "telefono", nullable = false, length = 20)
    private String telefono;
    @Column(name = "correo", nullable = true, length = 100)
    private String correo;
    @Column(name = "direccion", nullable = true, length = 150)
    private String direccion;
    @Column(name = "tipo_insumos_servicios", nullable = false, length = 100)
    private String tipoInsumosServicios;
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
    @PrePersist
    void inicializarFecha() { if (createdAt == null) createdAt = LocalDateTime.now(); }
}
