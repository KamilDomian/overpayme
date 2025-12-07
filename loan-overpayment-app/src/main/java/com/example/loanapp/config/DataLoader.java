package com.example.loanapp.config;

import com.example.loanapp.domain.AppUser;
import com.example.loanapp.domain.Loan;
import com.example.loanapp.repository.AppUserRepository;
import com.example.loanapp.repository.LoanRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

@Configuration
public class DataLoader implements CommandLineRunner {

    private final LoanRepository loanRepository;
    private final AppUserRepository appUserRepository;

    public DataLoader(LoanRepository loanRepository, AppUserRepository appUserRepository) {
        this.loanRepository = loanRepository;
        this.appUserRepository = appUserRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        if (loanRepository.count() > 0) return;

        AppUser user = new AppUser();
        user.setDisplayName("Default User");
        user.setEmail("user@example.com");
        appUserRepository.save(user);

        Loan l1 = new Loan();
        l1.setName("Kredyt hipoteczny");
        l1.setPrincipal(new BigDecimal("250000"));
        l1.setAnnualInterestRate(new BigDecimal("3.5"));
        l1.setTermInMonths(360);
        l1.setInstallmentType(Loan.InstallmentType.EQUAL);
        l1.setStartDate(LocalDate.now().minusYears(1));
        l1.setOwner(user);

        Loan l2 = new Loan();
        l2.setName("Kredyt samochodowy");
        l2.setPrincipal(new BigDecimal("40000"));
        l2.setAnnualInterestRate(new BigDecimal("6.0"));
        l2.setTermInMonths(60);
        l2.setInstallmentType(Loan.InstallmentType.EQUAL);
        l2.setStartDate(LocalDate.now().minusMonths(6));
        l2.setOwner(user);

        loanRepository.save(l1);
        loanRepository.save(l2);
    }
}
