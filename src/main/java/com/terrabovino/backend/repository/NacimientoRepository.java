package com.terrabovino.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.terrabovino.backend.model.Nacimiento;
public interface NacimientoRepository extends JpaRepository<Nacimiento, Long> {}
