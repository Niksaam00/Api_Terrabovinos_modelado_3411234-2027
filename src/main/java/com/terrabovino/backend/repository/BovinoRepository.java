package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.Bovino;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface BovinoRepository extends JpaRepository<Bovino, Long> {
    List<Bovino> findByFincaId(Long fincaId);
    Optional<Bovino> findByNumeroArete(String numeroArete);
}
