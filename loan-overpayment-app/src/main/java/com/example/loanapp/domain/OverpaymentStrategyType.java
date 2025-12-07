package com.example.loanapp.domain;

public enum OverpaymentStrategyType {
    SINGLE_LOAN_FIXED_MONTHLY,
    SINGLE_LOAN_LUMP_SUM,
    PORTFOLIO_AVALANCHE,
    PORTFOLIO_SNOWBALL,
    PORTFOLIO_CUSTOM_PRIORITY
}
