package com.example.loanapp.service.strategies;

import com.example.loanapp.domain.Loan;

import java.math.BigDecimal;
import java.util.*;

public class CustomPriorityStrategy implements OverpaymentStrategy {

    private final List<Long> priorityOrder;

    public CustomPriorityStrategy(List<Long> priorityOrder) {
        this.priorityOrder = priorityOrder != null ? priorityOrder : List.of();
    }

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

        List<Long> orderedIds = new ArrayList<>(priorityOrder);

        loans.stream().map(Loan::getId)
                .filter(id -> !orderedIds.contains(id))
                .forEach(orderedIds::add);

        BigDecimal remaining = totalExtra;

        for (Long loanId : orderedIds) {
            if (remaining.compareTo(BigDecimal.ZERO) <= 0) break;

            LoanState state = states.get(loanId);
            if (state == null) continue;

            if (state.getRemainingPrincipal().compareTo(BigDecimal.ZERO) <= 0) {
                continue;
            }

            BigDecimal principal = state.getRemainingPrincipal();
            BigDecimal extraForThis = remaining.min(principal);
            result.put(loanId, extraForThis);
            remaining = remaining.subtract(extraForThis);
        }

        return result;
    }
}
