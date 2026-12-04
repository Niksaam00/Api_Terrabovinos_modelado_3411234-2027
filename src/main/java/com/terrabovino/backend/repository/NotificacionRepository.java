package com.terrabovino.backend.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.terrabovino.backend.model.Notificacion;
public interface NotificacionRepository extends JpaRepository<Notificacion,Long> {}
