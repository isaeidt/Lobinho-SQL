package bcd.repository;

import bcd.model.DesafiosDistintivosFeitaId;
import bcd.model.DesafiosDistintivosFeita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface DesafiosDistintivosFeitaRepository extends JpaRepository<DesafiosDistintivosFeita, DesafiosDistintivosFeitaId> {

    /**
     * * @param idPessoa O ID do lobinho.
     * @param nomeDistintivo O nome do distintivo (Ex: "Lobo Pata Tenra").
     * @return A contagem de desafios completados.
     */
    @Query("SELECT COUNT(d) FROM DesafiosDistintivosFeita d JOIN d.desafio dd JOIN dd.distintivos dis WHERE d.pessoa.id = :idPessoa AND dis.nome = :nomeDistintivo")
    Long contarDesafiosCompletosPorDistintivo(
            @Param("idPessoa") Integer idPessoa,
            @Param("nomeDistintivo") String nomeDistintivo
    );
}