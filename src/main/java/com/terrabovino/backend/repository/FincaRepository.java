package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.Finca;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface FincaRepository extends JpaRepository<Finca, Long> {
    List<Finca> findByEstado(String estado);
}
