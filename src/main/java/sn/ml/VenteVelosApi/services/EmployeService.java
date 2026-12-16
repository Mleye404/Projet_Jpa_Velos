package sn.ml.VenteVelosApi.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sn.ml.VenteVelosApi.dto.EmployeSimple;
import sn.ml.VenteVelosApi.repositories.EmployeRepository;

import java.util.List;

@RequiredArgsConstructor
@Service
public class EmployeService {

    private final EmployeRepository employeRepository;

    public List<EmployeSimple> getAllEmployes(){
        return employeRepository.findAll().stream()
                .map(EmployeSimple::from)
                .toList();
    }
}