package bcd.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "Acampamentos")
public class Acampamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idAcampamentos")
    private Integer id;

    @Column(name = "nome", length = 255)
    private String nome;

    @Column(name = "data")
    private LocalDateTime data;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "NoitesAcampadas",
            joinColumns = @JoinColumn(name = "idAcampamentos"),
            inverseJoinColumns = @JoinColumn(name = "idPessoa")
    )
    private Set<Pessoa> participantes;
}