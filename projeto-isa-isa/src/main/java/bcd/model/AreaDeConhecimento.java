package bcd.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Set;

@Data
@NoArgsConstructor
@Entity
@Table(name = "AreaDeConhecimento")
public class AreaDeConhecimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idAreaDeConhecimento")
    private Integer id;

    @Column(name = "nome", nullable = false, length = 255)
    private String nome;

    @OneToMany(mappedBy = "areaConhecimento")
    private Set<Especialidades> especialidades;
}