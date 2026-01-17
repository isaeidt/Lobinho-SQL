package bcd.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@Entity
@Table(name = "Insignias")
public class Insignias {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idInsignia")
    private Integer id;

    @Column(name = "nome", length = 255)
    private String nome;

}