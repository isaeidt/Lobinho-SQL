package bcd.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Set;

@Data
@NoArgsConstructor
@Entity
@Table(name = "Especialidades")
public class Especialidades {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idEspecialidades")
    private Integer id;

    @Column(name = "nome", nullable = false, length = 255)
    private String nome;

    @ManyToOne
    @JoinColumn(name = "idAreaDeConhecimento", nullable = false)
    private AreaDeConhecimento areaConhecimento;

    @OneToMany(mappedBy = "especialidade")
    private Set<DesafiosDeEspecialidade> desafios;
}