package sn.ml.VenteVelosApi.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.ml.VenteVelosApi.dto.ClientSimple;
import sn.ml.VenteVelosApi.repositories.ClientRepository;

import java.util.List;

@RequiredArgsConstructor
@Service
public class ClientService {

    private final ClientRepository clientRepository;

    public List<ClientSimple> getAllClients(){
        return clientRepository.findAll().stream()
                .map(ClientSimple::from)
                .toList();
    }
}