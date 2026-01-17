package bcd.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "DesafiosDistintivosFeita")
public class DesafiosDistintivosFeita {

    @EmbeddedId
    private DesafiosDistintivosFeitaId id;

    @Column(name = "dataInicio")
    private LocalDateTime dataInicio;

    @Column(name = "dataFim")
    private LocalDateTime dataFim;

    @ManyToOne
    @MapsId("idDesafio")
    @JoinColumn(name = "idDesafiosDistintivos", insertable = false, updatable = false)
    private DesafiosDeDistintivos desafio;

    @ManyToOne
    @MapsId("idPessoa")
    @JoinColumn(name = "idPessoa", insertable = false, updatable = false)
    private Pessoa pessoa;
}