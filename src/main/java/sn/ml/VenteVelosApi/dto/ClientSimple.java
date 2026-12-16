package sn.ml.VenteVelosApi.dto;

import sn.ml.VenteVelosApi.entities.Adresse;
import sn.ml.VenteVelosApi.entities.Client;

public record ClientSimple(
        Integer id,
        String prenom,
        String nom,
        String email,
        String telephone,
        Adresse adresse) {

    public static ClientSimple from(Client c){
        return new ClientSimple(
                c.getId(),
                c.getPrenom(),
                c.getNom(),
                c.getEmail(),
                c.getTelephone(),
                c.getAdresse()
        );
    }
}