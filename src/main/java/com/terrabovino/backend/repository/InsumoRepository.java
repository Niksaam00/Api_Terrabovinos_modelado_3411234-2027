package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.Insumo;
import org.springframework.data.jpa.repository.JpaRepository;
public interface InsumoRepository extends JpaRepository<Insumo, Long> {}
