package bcd.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@Entity
@Table(name = "DesafioDeInsigniaFeita")
public class DesafioDeInsigniaFeita {

    @EmbeddedId
    private DesafioInsigniaFeitaId id;

    @Column(name = "data")
    private LocalDateTime data;

    @ManyToOne
    @MapsId("idDesafio")
    @JoinColumn(name = "idDesafios", insertable = false, updatable = false)
    private DesafiosDeInsignia desafio;

    @ManyToOne
    @MapsId("idPessoa")
    @JoinColumn(name = "idPessoa", insertable = false, updatable = false)
    private Pessoa pessoa;
}