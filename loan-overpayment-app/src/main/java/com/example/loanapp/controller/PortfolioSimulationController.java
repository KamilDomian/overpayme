package com.example.loanapp.controller;

import com.example.loanapp.dto.PortfolioSimulationRequest;
import com.example.loanapp.dto.PortfolioSimulationResult;
import com.example.loanapp.service.PortfolioSimulationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/portfolio-simulations")
@CrossOrigin(origins = "http://localhost:4200")
public class PortfolioSimulationController {

    private final PortfolioSimulationService portfolioSimulationService;

    public PortfolioSimulationController(PortfolioSimulationService portfolioSimulationService) {
        this.portfolioSimulationService = portfolioSimulationService;
    }

    @PostMapping
    public PortfolioSimulationResult simulate(@RequestBody PortfolioSimulationRequest request) {
        return portfolioSimulationService.simulate(request);
    }
}
