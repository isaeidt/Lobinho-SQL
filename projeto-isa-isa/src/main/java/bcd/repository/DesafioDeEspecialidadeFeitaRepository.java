package bcd.repository;

import bcd.model.DesafioDeEspecialidadeFeita;
import bcd.model.DesafioDeEspecialidadeFeitaId;
import bcd.model.Especialidades;
import bcd.model.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface DesafioDeEspecialidadeFeitaRepository extends JpaRepository<DesafioDeEspecialidadeFeita, DesafioDeEspecialidadeFeitaId> {

    @Query("SELECT COUNT(d) FROM DesafioDeEspecialidadeFeita d JOIN d.desafio dd JOIN dd.especialidade e WHERE d.pessoa.id = :idPessoa AND e.nome = :nomeEspecialidade")
    Long contarDesafiosFeitosPorEspecialidade(
            @Param("idPessoa") Integer idPessoa,
            @Param("nomeEspecialidade") String nomeEspecialidade
    );

    @Query("SELECT DISTINCT e FROM Especialidades e JOIN DesafiosDeEspecialidade dd ON e.id = dd.especialidade.id JOIN DesafioDeEspecialidadeFeita ddf ON dd.id = ddf.desafio.id WHERE ddf.pessoa.id = :idPessoa")
    List<Especialidades> findEspecialidadesConquistadasByPessoa(@Param("idPessoa") Integer idPessoa);

    @Query("SELECT DISTINCT p FROM Pessoa p JOIN DesafioDeEspecialidadeFeita ddf ON p.id = ddf.pessoa.id JOIN ddf.desafio dd JOIN dd.especialidade e WHERE e.nome = :nomeEsp")
    List<Pessoa> findJovensByEspecialidade(@Param("nomeEsp") String nomeEsp);
}