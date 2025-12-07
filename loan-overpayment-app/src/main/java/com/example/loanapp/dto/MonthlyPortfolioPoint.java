package com.example.loanapp.dto;

import java.math.BigDecimal;
import java.util.Map;

public class MonthlyPortfolioPoint {

    private int monthIndex;
    private BigDecimal totalPrincipalRemaining;
    private Map<Long, BigDecimal> principalPerLoan;

    public MonthlyPortfolioPoint() {
    }

    public int getMonthIndex() {
        return monthIndex;
    }

    public void setMonthIndex(int monthIndex) {
        this.monthIndex = monthIndex;
    }

    public BigDecimal getTotalPrincipalRemaining() {
        return totalPrincipalRemaining;
    }

    public void setTotalPrincipalRemaining(BigDecimal totalPrincipalRemaining) {
        this.totalPrincipalRemaining = totalPrincipalRemaining;
    }

    public Map<Long, BigDecimal> getPrincipalPerLoan() {
        return principalPerLoan;
    }

    public void setPrincipalPerLoan(Map<Long, BigDecimal> principalPerLoan) {
        this.principalPerLoan = principalPerLoan;
    }
}
