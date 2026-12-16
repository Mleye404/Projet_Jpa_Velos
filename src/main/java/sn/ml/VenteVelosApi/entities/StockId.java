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
public class StockId implements Serializable {
    @Serial
    private static final long serialVersionUID = -3552435620124685016L;
    @NotNull
    @Column(name = "MAGASIN_ID", nullable = false)
    private Integer magasinId;

    @NotNull
    @Column(name = "PRODUIT_ID", nullable = false)
    private Integer produitId;


}