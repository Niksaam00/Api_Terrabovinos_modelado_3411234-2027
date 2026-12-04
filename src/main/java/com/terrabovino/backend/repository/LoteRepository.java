package com.terrabovino.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.terrabovino.backend.model.Lote;

public interface LoteRepository extends JpaRepository<Lote, Long> {
    List<Lote> findByFincaId(Long fincaId);
}
