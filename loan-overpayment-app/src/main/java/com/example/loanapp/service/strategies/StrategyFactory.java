package com.example.loanapp.service.strategies;

import com.example.loanapp.domain.OverpaymentStrategyType;

import java.util.List;

public class StrategyFactory {

    public OverpaymentStrategy getStrategy(OverpaymentStrategyType type, List<Long> priorityOrderForCustom) {
        return switch (type) {
            case PORTFOLIO_AVALANCHE, SINGLE_LOAN_FIXED_MONTHLY -> new AvalancheStrategy();
            case PORTFOLIO_SNOWBALL -> new SnowballStrategy();
            case PORTFOLIO_CUSTOM_PRIORITY -> new CustomPriorityStrategy(priorityOrderForCustom);
            case SINGLE_LOAN_LUMP_SUM -> new AvalancheStrategy();
        };
    }
}
