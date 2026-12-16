package sn.ml.VenteVelosApi.dto;

import sn.ml.VenteVelosApi.entities.Produit;

import java.math.BigDecimal;

public record ProduitSimple(
        Integer id,
        String nom,
        String marque,
        String categorie,
        Short anneeModel,
        BigDecimal prixDepart) {

    public static ProduitSimple from(Produit p){
        return new ProduitSimple(
                p.getId(),
                p.getNom(),
                p.getMarque().getNom(),
                p.getCategorie().getNom(),
                p.getAnneeModel(),
                p.getPrixDepart()
        );
    }
}