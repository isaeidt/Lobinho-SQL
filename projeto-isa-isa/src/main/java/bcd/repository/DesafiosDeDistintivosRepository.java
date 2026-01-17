package bcd.repository;

import bcd.model.DesafiosDeDistintivos;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DesafiosDeDistintivosRepository extends JpaRepository<DesafiosDeDistintivos, Integer> {
    List<DesafiosDeDistintivos> findAllByDistintivos_Nome(String nomeDistintivo);
}