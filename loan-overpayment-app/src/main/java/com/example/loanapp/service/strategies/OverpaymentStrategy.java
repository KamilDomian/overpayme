package com.example.loanapp.service.strategies;

import com.example.loanapp.domain.Loan;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface OverpaymentStrategy {

    Map<Long, BigDecimal> allocateOverpayment(
            List<Loan> loans,
            Map<Long, LoanState> states,
            BigDecimal totalExtra,
            int monthIndex
    );
}
