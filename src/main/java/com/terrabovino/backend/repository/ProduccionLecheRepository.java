package com.terrabovino.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.terrabovino.backend.model.ProduccionLeche;

public interface ProduccionLecheRepository extends JpaRepository<ProduccionLeche, Long> {
    List<ProduccionLeche> findByBovinoId(Long bovinoId);
}
