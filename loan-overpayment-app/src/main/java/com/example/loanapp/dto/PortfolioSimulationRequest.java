package com.example.loanapp.dto;

import com.example.loanapp.domain.OverpaymentStrategyType;

import java.math.BigDecimal;
import java.util.List;

public class PortfolioSimulationRequest {

    private List<Long> loanIds;
    private OverpaymentStrategyType strategyType;
    private BigDecimal overpaymentBudget;
    private Integer startMonth;
    private List<Long> priorityLoanOrder;

    public PortfolioSimulationRequest() {
    }

    public List<Long> getLoanIds() {
        return loanIds;
    }

    public void setLoanIds(List<Long> loanIds) {
        this.loanIds = loanIds;
    }

    public OverpaymentStrategyType getStrategyType() {
        return strategyType;
    }

    public void setStrategyType(OverpaymentStrategyType strategyType) {
        this.strategyType = strategyType;
    }

    public BigDecimal getOverpaymentBudget() {
        return overpaymentBudget;
    }

    public void setOverpaymentBudget(BigDecimal overpaymentBudget) {
        this.overpaymentBudget = overpaymentBudget;
    }

    public Integer getStartMonth() {
        return startMonth;
    }

    public void setStartMonth(Integer startMonth) {
        this.startMonth = startMonth;
    }

    public List<Long> getPriorityLoanOrder() {
        return priorityLoanOrder;
    }

    public void setPriorityLoanOrder(List<Long> priorityLoanOrder) {
        this.priorityLoanOrder = priorityLoanOrder;
    }
}
