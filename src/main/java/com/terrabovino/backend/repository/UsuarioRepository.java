package com.terrabovino.backend.repository;
import com.terrabovino.backend.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {}
