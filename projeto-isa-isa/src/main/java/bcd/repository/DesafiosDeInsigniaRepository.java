package bcd.repository;

import bcd.model.DesafiosDeInsignia;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DesafiosDeInsigniaRepository extends JpaRepository<DesafiosDeInsignia, Integer> {
    List<DesafiosDeInsignia> findAllByInsignia_Id(Integer id);
}