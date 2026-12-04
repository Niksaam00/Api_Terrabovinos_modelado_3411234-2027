package com.terrabovino.backend.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.terrabovino.backend.model.Permiso;
public interface PermisoRepository extends JpaRepository<Permiso,Long> {}
