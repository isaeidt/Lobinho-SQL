package bcd.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "ProblemasSaude")
public class ProblemasSaude {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idProblemasSaude")
    private Integer id;

    @Column(name = "tipoProblema", length = 255)
    private String tipoProblema;

    @Column(name = "descricao", length = 255)
    private String descricao;

    @ManyToMany(mappedBy = "problemasSaude")
    private Set<Pessoa> lobinhos;

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ProblemasSaude)) return false;
        ProblemasSaude p = (ProblemasSaude) o;
        return id != null && id.equals(p.getId());
    }
}