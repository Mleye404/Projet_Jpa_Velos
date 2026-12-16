package sn.ml.VenteVelosApi.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Embeddable
public class Adresse {

    @Size(max = 255)
    @Column(name = "ADRESSE")
    private String rue;

    @Size(max = 255)
    @Column(name = "VILLE")
    private String ville;

    @Size(max = 25)
    @Column(name = "ETAT", length = 25)
    private String etat;

    @Size(max = 5)
    @Column(name = "CODE_ZIP", length = 5)
    private String codeZip;
}