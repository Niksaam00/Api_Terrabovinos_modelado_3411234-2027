package com.terrabovino.backend.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.terrabovino.backend.model.Bovino;

public interface BovinoRepository extends JpaRepository<Bovino, Long> {
    List<Bovino> findByFincaId(Long fincaId);
    Optional<Bovino> findByNumeroArete(String numeroArete);
}
