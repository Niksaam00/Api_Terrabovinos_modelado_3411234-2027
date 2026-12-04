package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.Nacimiento;
import org.springframework.data.jpa.repository.JpaRepository;
public interface NacimientoRepository extends JpaRepository<Nacimiento, Long> {}
