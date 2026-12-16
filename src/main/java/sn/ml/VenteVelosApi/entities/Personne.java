package sn.ml.VenteVelosApi.entities;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass
public abstract class Personne {

    @Size(max = 255)
    @NotNull
    @Column(name = "PRENOM", nullable = false)
    private String prenom;

    @Size(max = 255)
    @NotNull
    @Column(name = "NOM", nullable = false)
    private String nom;

    @Size(max = 255)
    @NotNull
    @Column(name = "EMAIL", nullable = false)
    private String email;

    @Size(max = 25)
    @Column(name = "TELEPHONE", length = 25)
    private String telephone;
}