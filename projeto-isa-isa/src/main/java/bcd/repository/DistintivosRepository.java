package bcd.repository;

import bcd.model.Distintivos;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DistintivosRepository extends JpaRepository<Distintivos, Integer> {
    Optional<Distintivos> findByNome(String nome);
}