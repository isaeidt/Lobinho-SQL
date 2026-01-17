package bcd.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Set;

@Data
@NoArgsConstructor
@Entity
@Table(name = "Distintivos")
public class Distintivos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idDistintivos")
    private Integer id;

    @Column(name = "nome", length = 45)
    private String nome;

    @OneToMany(mappedBy = "distintivos")
    private Set<DesafiosDeDistintivos> desafios;

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Distintivos)) return false;
        Distintivos d = (Distintivos) o;
        return id != null && id.equals(d.getId());
    }
}