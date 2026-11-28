package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.Actividad;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;


public interface ActividadRepository extends JpaRepository<Actividad, Long> {
    List<Actividad> findByFincaId(Long fincaId);
    List<Actividad> findByEstado(String estado);
}
