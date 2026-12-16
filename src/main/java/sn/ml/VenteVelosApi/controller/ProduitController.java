package sn.ml.VenteVelosApi.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import sn.ml.VenteVelosApi.dto.ProduitSimple;
import sn.ml.VenteVelosApi.services.ProduitService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/produits")
public class ProduitController {

    private final ProduitService produitService;

    @Operation(
            summary = "Liste les produits",
            description = "Retourne la liste de tous les produits"
    )
    @GetMapping
    public List<ProduitSimple> getAll(){
        return produitService.getAllProduits();
    }
}