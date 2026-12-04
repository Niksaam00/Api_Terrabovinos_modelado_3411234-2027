package com.terrabovino.backend.repository;

import com.terrabovino.backend.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ClienteRepository extends JpaRepository<Cliente, Long> {}
