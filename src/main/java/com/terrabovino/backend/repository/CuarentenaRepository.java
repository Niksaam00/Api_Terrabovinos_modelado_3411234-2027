package com.terrabovino.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.terrabovino.backend.model.Cuarentena;
public interface CuarentenaRepository extends JpaRepository<Cuarentena, Long> {}
