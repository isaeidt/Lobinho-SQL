package bcd.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "DesafioDeEspecialidadeFeita")
public class DesafioDeEspecialidadeFeita {

    @EmbeddedId
    private DesafioDeEspecialidadeFeitaId id;

    @Column(name = "data")
    private LocalDateTime data;

    @ManyToOne
    @MapsId("idDesafio")
    @JoinColumn(name = "idDesafios", insertable = false, updatable = false)
    private DesafiosDeEspecialidade desafio;

    @ManyToOne
    @MapsId("idPessoa")
    @JoinColumn(name = "idPessoa", insertable = false, updatable = false)
    private Pessoa pessoa;
}