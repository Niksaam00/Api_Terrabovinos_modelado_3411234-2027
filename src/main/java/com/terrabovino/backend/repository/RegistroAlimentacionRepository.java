package com.terrabovino.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.terrabovino.backend.model.RegistroAlimentacion;
public interface RegistroAlimentacionRepository extends JpaRepository<RegistroAlimentacion, Long> {}
