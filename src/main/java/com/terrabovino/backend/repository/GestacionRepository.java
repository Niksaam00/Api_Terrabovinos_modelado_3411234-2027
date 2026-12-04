package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.Gestacion;
import org.springframework.data.jpa.repository.JpaRepository;
public interface GestacionRepository extends JpaRepository<Gestacion, Long> {}
