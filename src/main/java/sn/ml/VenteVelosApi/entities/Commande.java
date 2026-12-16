package sn.ml.VenteVelosApi.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "commande", catalog = "vente")
public class Commande {
    @Id
    @Column(name = "NUMERO", nullable = false)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "CLIENT_ID")
    private Client client;

    @NotNull
    @Column(name = "STATUT", nullable = false)
    private Byte statut;

    @NotNull
    @Column(name = "DATE_COMMANDE", nullable = false)
    private LocalDate dateCommande;

    @NotNull
    @Column(name = "DATE_LIVRAISON_VOULUE", nullable = false)
    private LocalDate dateLivraisonVoulue;

    @Column(name = "DATE_LIVRAISON")
    private LocalDate dateLivraison;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "MAGASIN_ID", nullable = false)
    private Magasin magasin;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "VENDEUR_ID", nullable = false)
    private Employe vendeur;


}