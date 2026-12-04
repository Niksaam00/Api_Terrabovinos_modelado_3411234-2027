package com.terrabovino.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.terrabovino.backend.model.RegistroEnfermedad;
public interface RegistroEnfermedadRepository extends JpaRepository<RegistroEnfermedad, Long> {}
