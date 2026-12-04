package com.terrabovino.backend.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.terrabovino.backend.model.Pesaje;
public interface PesajeRepository extends JpaRepository<Pesaje,Long> {
 List<Pesaje> findAllByOrderByFechaPesajeDescIdDesc();
}
