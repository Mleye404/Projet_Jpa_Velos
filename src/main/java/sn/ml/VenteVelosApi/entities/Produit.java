package sn.ml.VenteVelosApi.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Table(name = "produit", catalog = "production")
public class Produit {
    @Id
    @Column(name = "ID", nullable = false)
    private Integer id;

    @Size(max = 255)
    @NotNull
    @Column(name = "NOM", nullable = false)
    private String nom;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "MARQUE_ID", nullable = false)
    private Marque marque;

    @NotNull
    @ManyToOne
    @JoinColumn(name = "CATEGORIE_ID", nullable = false)
    private Categorie categorie;

    @NotNull
    @Column(name = "ANNEE_MODEL", nullable = false)
    private Short anneeModel;

    @NotNull
    @Column(name = "PRIX_DEPART", nullable = false, precision = 10, scale = 2)
    private BigDecimal prixDepart;


}