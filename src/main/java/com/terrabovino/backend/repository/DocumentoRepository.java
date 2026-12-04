package com.terrabovino.backend.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.terrabovino.backend.model.Documento;
public interface DocumentoRepository extends JpaRepository<Documento,Long> {}
