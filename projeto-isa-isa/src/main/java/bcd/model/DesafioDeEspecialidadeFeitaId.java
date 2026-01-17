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
public class DesafioDeEspecialidadeFeitaId implements Serializable {

    @Column(name = "idDesafios")
    private Integer idDesafio;

    @Column(name = "idPessoa")
    private Integer idPessoa;
}