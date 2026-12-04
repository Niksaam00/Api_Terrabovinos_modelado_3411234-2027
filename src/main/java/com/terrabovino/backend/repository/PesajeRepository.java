package com.terrabovino.backend.repository;
import com.terrabovino.backend.model.Pesaje;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PesajeRepository extends JpaRepository<Pesaje,Long> {
 List<Pesaje> findAllByOrderByFechaPesajeDescIdDesc();
}
