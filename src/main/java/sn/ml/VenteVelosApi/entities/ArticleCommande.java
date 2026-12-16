package sn.ml.VenteVelosApi.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "article_commande", catalog = "vente")
public class ArticleCommande {
    @EmbeddedId
    private ArticleCommandeId id;

    @MapsId("numeroCommande")
    @ManyToOne
    @JoinColumn(name = "NUMERO_COMMANDE", nullable = false)
    private Commande commande;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "PRODUIT_ID", nullable = false)
    private Produit produit;

    @NotNull
    @Column(name = "QUANTITE", nullable = false)
    private Integer quantite;

    @NotNull
    @Column(name = "PRIX_DEPART", nullable = false, precision = 10, scale = 2)
    private BigDecimal prixDepart;

    @NotNull
    @Column(name = "REMISE", nullable = false, precision = 10, scale = 2)
    private BigDecimal remise;


}