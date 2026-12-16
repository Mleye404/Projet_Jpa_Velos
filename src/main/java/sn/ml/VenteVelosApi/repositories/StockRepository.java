package sn.ml.VenteVelosApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import sn.ml.VenteVelosApi.dto.StockProduit;
import sn.ml.VenteVelosApi.entities.Stock;
import sn.ml.VenteVelosApi.entities.StockId;

import java.util.List;

public interface StockRepository extends JpaRepository<Stock, StockId> {

    @Query("select new sn.ml.VenteVelosApi.dto.StockProduit(p.id, p.nom, coalesce(sum(s.quantite), 0L))" +
            " from Produit p left join Stock s on s.produit = p" +
            " group by p.id, p.nom" +
            " order by p.id")
    List<StockProduit> stockParProduit();
}