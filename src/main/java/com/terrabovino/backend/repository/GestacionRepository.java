package com.terrabovino.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.terrabovino.backend.model.Gestacion;
public interface GestacionRepository extends JpaRepository<Gestacion, Long> {}
