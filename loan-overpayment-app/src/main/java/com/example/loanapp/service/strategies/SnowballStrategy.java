package com.example.loanapp.service.strategies;

import com.example.loanapp.domain.Loan;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;

public class SnowballStrategy implements OverpaymentStrategy {

    @Override
    public Map<Long, BigDecimal> allocateOverpayment(
            List<Loan> loans,
            Map<Long, LoanState> states,
            BigDecimal totalExtra,
            int monthIndex
    ) {
        Map<Long, BigDecimal> result = new HashMap<>();

        if (totalExtra == null || totalExtra.compareTo(BigDecimal.ZERO) <= 0) {
            return result;
        }

        List<Loan> activeLoans = loans.stream()
                .filter(l -> states.get(l.getId()).getRemainingPrincipal().compareTo(BigDecimal.ZERO) > 0)
                .sorted(Comparator.comparing(
                        l -> states.get(l.getId()).getRemainingPrincipal()
                ))
                .collect(Collectors.toList());

        BigDecimal remaining = totalExtra;

        for (Loan loan : activeLoans) {
            if (remaining.compareTo(BigDecimal.ZERO) <= 0) break;

            LoanState state = states.get(loan.getId());
            BigDecimal principal = state.getRemainingPrincipal();

            BigDecimal extraForThis = remaining.min(principal);
            result.put(loan.getId(), extraForThis);
            remaining = remaining.subtract(extraForThis);
        }

        return result;
    }
}
