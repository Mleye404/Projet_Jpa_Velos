package sn.ml.VenteVelosApi.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.ml.VenteVelosApi.entities.Employe;

public interface EmployeRepository extends JpaRepository<Employe, Integer> {
}