package com.example.loanapp.dto;

import java.math.BigDecimal;
import java.util.List;

public class PortfolioSimulationResult {

    private BigDecimal totalInterestWithoutOverpayment;
    private BigDecimal totalInterestWithOverpayment;
    private Integer monthsWithoutOverpayment;
    private Integer monthsWithOverpayment;
    private BigDecimal savingsOnInterest;
    private Integer monthsShorter;
    private List<MonthlyPortfolioPoint> monthlyPoints;

    public PortfolioSimulationResult() {
    }

    public BigDecimal getTotalInterestWithoutOverpayment() {
        return totalInterestWithoutOverpayment;
    }

    public void setTotalInterestWithoutOverpayment(BigDecimal totalInterestWithoutOverpayment) {
        this.totalInterestWithoutOverpayment = totalInterestWithoutOverpayment;
    }

    public BigDecimal getTotalInterestWithOverpayment() {
        return totalInterestWithOverpayment;
    }

    public void setTotalInterestWithOverpayment(BigDecimal totalInterestWithOverpayment) {
        this.totalInterestWithOverpayment = totalInterestWithOverpayment;
    }

    public Integer getMonthsWithoutOverpayment() {
        return monthsWithoutOverpayment;
    }

    public void setMonthsWithoutOverpayment(Integer monthsWithoutOverpayment) {
        this.monthsWithoutOverpayment = monthsWithoutOverpayment;
    }

    public Integer getMonthsWithOverpayment() {
        return monthsWithOverpayment;
    }

    public void setMonthsWithOverpayment(Integer monthsWithOverpayment) {
        this.monthsWithOverpayment = monthsWithOverpayment;
    }

    public BigDecimal getSavingsOnInterest() {
        return savingsOnInterest;
    }

    public void setSavingsOnInterest(BigDecimal savingsOnInterest) {
        this.savingsOnInterest = savingsOnInterest;
    }

    public Integer getMonthsShorter() {
        return monthsShorter;
    }

    public void setMonthsShorter(Integer monthsShorter) {
        this.monthsShorter = monthsShorter;
    }

    public List<MonthlyPortfolioPoint> getMonthlyPoints() {
        return monthlyPoints;
    }

    public void setMonthlyPoints(List<MonthlyPortfolioPoint> monthlyPoints) {
        this.monthlyPoints = monthlyPoints;
    }
}
