package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.Finca;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FincaRepository extends JpaRepository<Finca, Long> {
}
