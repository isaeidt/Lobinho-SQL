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
@Table(name = "Pessoa")
public class Pessoa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idPessoa")
    private Integer id;

    @Column(name = "nome", nullable = false, length = 255)
    private String nome;

    @Column(name = "dataNascimento")
    private LocalDateTime dataNascimento;

    @Column(name = "telefone", length = 45)
    private String telefone;

    @Column(name = "email", length = 255)
    private String email;


    @ManyToOne
    @JoinColumn(name = "idTipoSanguineo", nullable = false)
    private TipoSanguineo tipoSanguineo;

    @ManyToMany(mappedBy = "participantes", fetch = FetchType.EAGER)
    private Set<Acampamento> acampamentos;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "Vinculo",
            joinColumns = @JoinColumn(name = "idPessoa"),
            inverseJoinColumns = @JoinColumn(name = "idResponsavel")
    )
    private Set<Responsavel> responsaveis;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "DadosSaude",
            joinColumns = @JoinColumn(name = "idPessoa"),
            inverseJoinColumns = @JoinColumn(name = "idProblemasSaude")
    )
    private Set<ProblemasSaude> problemasSaude;

    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Pessoa)) return false;
        Pessoa p = (Pessoa) o;
        return id != null && id.equals(p.getId());
    }
}