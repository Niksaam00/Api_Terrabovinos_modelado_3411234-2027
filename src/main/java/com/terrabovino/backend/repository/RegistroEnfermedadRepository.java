package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.RegistroEnfermedad;
import org.springframework.data.jpa.repository.JpaRepository;
public interface RegistroEnfermedadRepository extends JpaRepository<RegistroEnfermedad, Long> {}
