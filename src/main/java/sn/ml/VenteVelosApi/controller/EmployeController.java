package sn.ml.VenteVelosApi.controller;

import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import sn.ml.VenteVelosApi.dto.EmployeSimple;
import sn.ml.VenteVelosApi.services.EmployeService;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/employes")
public class EmployeController {

    private final EmployeService employeService;

    @Operation(
            summary = "Liste les employés",
            description = "Retourne la liste de tous les employés"
    )
    @GetMapping
    public List<EmployeSimple> getAll(){
        return employeService.getAllEmployes();
    }
}