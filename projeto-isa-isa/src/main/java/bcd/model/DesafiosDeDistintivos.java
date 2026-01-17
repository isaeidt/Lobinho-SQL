package bcd.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@Entity
@Table(name = "DesafiosDeDistintivos")
public class DesafiosDeDistintivos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idDesafiosDeDistintivos")
    private Integer id;

    @Column(name = "descricao", length = 100)
    private String descricao;

    @ManyToOne
    @JoinColumn(name = "idDistintivos", nullable = false)
    private Distintivos distintivos;

    @Override
    public int hashCode() {
        return id != null ? id.hashCode() : 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DesafiosDeDistintivos)) return false;
        DesafiosDeDistintivos d = (DesafiosDeDistintivos) o;
        return id != null && id.equals(d.getId());
    }
}