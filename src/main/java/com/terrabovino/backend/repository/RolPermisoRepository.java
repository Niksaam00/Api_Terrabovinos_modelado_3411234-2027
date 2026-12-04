package com.terrabovino.backend.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.terrabovino.backend.model.RolPermiso;
import com.terrabovino.backend.model.RolPermisoId;
public interface RolPermisoRepository extends JpaRepository<RolPermiso,RolPermisoId> {}
