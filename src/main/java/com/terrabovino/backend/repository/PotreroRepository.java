package com.terrabovino.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.terrabovino.backend.model.Potrero;

public interface PotreroRepository extends JpaRepository<Potrero, Long> {
    List<Potrero> findByFincaId(Long fincaId);
}
