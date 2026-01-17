package bcd.repository;

import bcd.model.Especialidades;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface EspecialidadesRepository extends JpaRepository<Especialidades, Integer> {
    Optional<Especialidades> findByNome(String nome);
}