package sn.ml.VenteVelosApi.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import sn.ml.VenteVelosApi.dto.ClientSimple;
import sn.ml.VenteVelosApi.services.ClientService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/clients")
public class ClientController {

    private final ClientService clientService;

    @Operation(
            summary = "Liste les clients",
            description = "Retourne la liste de tous les clients avec leur adresse"
    )
    @GetMapping
    public List<ClientSimple> getAll(){
        return clientService.getAllClients();
    }
}