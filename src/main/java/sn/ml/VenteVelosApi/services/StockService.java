package sn.ml.VenteVelosApi.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.ml.VenteVelosApi.dto.StockProduit;
import sn.ml.VenteVelosApi.repositories.StockRepository;

import java.util.List;

@RequiredArgsConstructor
@Service
public class StockService {

    private final StockRepository stockRepository;

    public List<StockProduit> getStockParProduit(){
        return stockRepository.stockParProduit();
    }
}