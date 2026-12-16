package sn.ml.VenteVelosApi.dto;

import sn.ml.VenteVelosApi.entities.Employe;

public record EmployeSimple(
        Integer id,
        String prenom,
        String nom,
        String email,
        String telephone,
        Boolean actif,
        String magasin,
        String manager) {

    public static EmployeSimple from(Employe e){
        return new EmployeSimple(
                e.getId(),
                e.getPrenom(),
                e.getNom(),
                e.getEmail(),
                e.getTelephone(),
                e.getActif(),
                e.getMagasin().getNom(),
                e.getManager()==null?null: e.getManager().getPrenom()+" "+e.getManager().getNom()
        );
    }
}