package com.example.loanapp.service.strategies;

import java.math.BigDecimal;

public class LoanState {

    private BigDecimal remainingPrincipal;
    private int monthsPaid;

    public LoanState(BigDecimal remainingPrincipal) {
        this.remainingPrincipal = remainingPrincipal;
        this.monthsPaid = 0;
    }

    public BigDecimal getRemainingPrincipal() {
        return remainingPrincipal;
    }

    public void setRemainingPrincipal(BigDecimal remainingPrincipal) {
        this.remainingPrincipal = remainingPrincipal;
    }

    public int getMonthsPaid() {
        return monthsPaid;
    }

    public void incrementMonthsPaid() {
        this.monthsPaid++;
    }
}
