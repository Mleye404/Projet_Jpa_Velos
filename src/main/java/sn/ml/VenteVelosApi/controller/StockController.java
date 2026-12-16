package sn.ml.VenteVelosApi.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import sn.ml.VenteVelosApi.dto.StockProduit;
import sn.ml.VenteVelosApi.services.StockService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/stocks")
public class StockController {

    private final StockService stockService;

    @Operation(
            summary = "Stock restant par produit",
            description = "Retourne le stock restant de chaque produit, tous magasins confondus"
    )
    @GetMapping
    public List<StockProduit> getStockParProduit(){
        return stockService.getStockParProduit();
    }
}