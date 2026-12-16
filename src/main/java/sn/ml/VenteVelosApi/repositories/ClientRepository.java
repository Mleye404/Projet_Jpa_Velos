package sn.ml.VenteVelosApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ml.VenteVelosApi.entities.Client;

public interface ClientRepository extends JpaRepository<Client, Integer> {
}