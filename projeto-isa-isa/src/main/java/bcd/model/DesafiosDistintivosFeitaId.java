package bcd.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DesafiosDistintivosFeitaId implements Serializable {

    @Column(name = "idDesafiosDistintivos")
    private Integer idDesafio;

    @Column(name = "idPessoa")
    private Integer idPessoa;
}