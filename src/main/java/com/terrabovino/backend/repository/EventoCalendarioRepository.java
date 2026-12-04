package com.terrabovino.backend.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.terrabovino.backend.model.EventoCalendario;
public interface EventoCalendarioRepository extends JpaRepository<EventoCalendario,Long> {}
