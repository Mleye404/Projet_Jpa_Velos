package sn.ml.VenteVelosApi.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.ml.VenteVelosApi.dto.ProduitSimple;
import sn.ml.VenteVelosApi.repositories.ProduitRepository;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ProduitService {

    private final ProduitRepository produitRepository;

    public List<ProduitSimple> getAllProduits(){
        return produitRepository.findAll().stream()
                .map(ProduitSimple::from)
                .toList();
    }
}