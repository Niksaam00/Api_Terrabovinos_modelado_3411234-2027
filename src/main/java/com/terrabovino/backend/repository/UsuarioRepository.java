package com.terrabovino.backend.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.terrabovino.backend.model.Usuario;
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {}
