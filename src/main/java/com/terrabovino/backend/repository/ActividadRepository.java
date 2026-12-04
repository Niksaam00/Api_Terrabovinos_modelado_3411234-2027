package com.terrabovino.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.terrabovino.backend.model.Actividad;

public interface ActividadRepository extends JpaRepository<Actividad, Long> {
    List<Actividad> findByFincaId(Long fincaId);
}
