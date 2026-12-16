package sn.ml.VenteVelosApi.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "stock", catalog = "production")
public class Stock {
    @EmbeddedId
    private StockId id;

    @MapsId("magasinId")
    @ManyToOne
    @JoinColumn(name = "MAGASIN_ID", nullable = false)
    private Magasin magasin;

    @MapsId("produitId")
    @ManyToOne
    @JoinColumn(name = "PRODUIT_ID", nullable = false)
    private Produit produit;

    @NotNull
    @Column(name = "QUANTITE", nullable = false)
    private Integer quantite;


}