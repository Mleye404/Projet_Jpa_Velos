package sn.ml.VenteVelosApi.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

import java.io.Serial;
import java.io.Serializable;

@Getter
@Setter
@EqualsAndHashCode
@Embeddable
public class ArticleCommandeId implements Serializable {
    @Serial
    private static final long serialVersionUID = -1945794772258486693L;
    @NotNull
    @Column(name = "NUMERO_COMMANDE", nullable = false)
    private Integer numeroCommande;

    @NotNull
    @Column(name = "LIGNE", nullable = false)
    private Integer ligne;


}