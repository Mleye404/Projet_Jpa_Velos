package sn.ml.VenteVelosApi.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "magasin", catalog = "vente")
public class Magasin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID", nullable = false)
    private Integer id;

    @Size(max = 255)
    @NotNull
    @Column(name = "NOM", nullable = false)
    private String nom;

    @Size(max = 25)
    @Column(name = "TELEPHONE", length = 25)
    private String telephone;

    @Size(max = 255)
    @Column(name = "EMAIL")
    private String email;

    @Embedded
    private Adresse adresse;

}