package bcd.repository;

import bcd.model.DesafioDeInsigniaFeita;
import bcd.model.DesafioInsigniaFeitaId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DesafioDeInsigniaFeitaRepository extends JpaRepository<DesafioDeInsigniaFeita, DesafioInsigniaFeitaId> {

    @Query("SELECT COUNT(d) FROM DesafioDeInsigniaFeita d " +
            "JOIN d.desafio dd " +
            "JOIN dd.insignia i " +
            "WHERE d.pessoa.id = :idPessoa AND i.nome = :nomeInsignia")
    Long contarDesafiosFeitosPorInsignia(
            @Param("idPessoa") Integer idPessoa,
            @Param("nomeInsignia") String nomeInsignia
    );
}