package bcd.repository;

import bcd.model.TipoSanguineo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface TipoSanguineoRepository extends JpaRepository<TipoSanguineo, Integer> {
    Optional<TipoSanguineo> findByTipo(String tipo);
}