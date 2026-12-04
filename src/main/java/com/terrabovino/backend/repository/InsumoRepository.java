package com.terrabovino.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.terrabovino.backend.model.Insumo;
public interface InsumoRepository extends JpaRepository<Insumo, Long> {}
