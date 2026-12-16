package sn.ml.VenteVelosApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ml.VenteVelosApi.entities.Produit;

public interface ProduitRepository extends JpaRepository<Produit, Integer> {
}