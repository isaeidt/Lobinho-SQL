package bcd.repository;

import bcd.model.DesafiosDeEspecialidade;
import bcd.model.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DesafiosDeEspecialidadeRepository extends JpaRepository<DesafiosDeEspecialidade, Integer> {
    List<DesafiosDeEspecialidade> findAllByEspecialidade_Nome(String nomeEspecialidade);
    @Query("SELECT DISTINCT p FROM Pessoa p JOIN DesafioDeEspecialidadeFeita ddf ON p.id = ddf.pessoa.id JOIN ddf.desafio dd JOIN dd.especialidade e WHERE e.nome = :nomeEsp")
    List<Pessoa> findJovensByEspecialidade(@Param("nomeEsp") String nomeEsp);
}