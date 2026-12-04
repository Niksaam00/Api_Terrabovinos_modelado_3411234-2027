package com.terrabovino.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.terrabovino.backend.model.Cliente;
public interface ClienteRepository extends JpaRepository<Cliente, Long> {}
