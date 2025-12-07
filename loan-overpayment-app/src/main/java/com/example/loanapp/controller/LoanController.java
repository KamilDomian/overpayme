package com.example.loanapp.controller;

import com.example.loanapp.domain.Loan;
import com.example.loanapp.repository.LoanRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
@CrossOrigin(origins = "http://localhost:4200")
public class LoanController {

    private final LoanRepository loanRepository;

    public LoanController(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
    }

    @GetMapping
    public List<Loan> getAll() {
        return loanRepository.findAll();
    }

    @GetMapping("/{id}")
    public Loan getOne(@PathVariable Long id) {
        return loanRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Loan not found"));
    }

    @PostMapping
    public Loan create(@RequestBody Loan loan) {
        return loanRepository.save(loan);
    }

    @PutMapping("/{id}")
    public Loan update(@PathVariable Long id, @RequestBody Loan loan) {
        loan.setId(id);
        return loanRepository.save(loan);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        loanRepository.deleteById(id);
    }
}
