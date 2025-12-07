package com.example.loanapp.service;

import com.example.loanapp.domain.Loan;
import com.example.loanapp.dto.MonthlyPortfolioPoint;
import com.example.loanapp.dto.PortfolioSimulationRequest;
import com.example.loanapp.dto.PortfolioSimulationResult;
import com.example.loanapp.repository.LoanRepository;
import com.example.loanapp.service.strategies.LoanState;
import com.example.loanapp.service.strategies.OverpaymentStrategy;
import com.example.loanapp.service.strategies.StrategyFactory;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;

@Service
public class PortfolioSimulationService {

    private final LoanRepository loanRepository;
    private final StrategyFactory strategyFactory;

    public PortfolioSimulationService(LoanRepository loanRepository) {
        this.loanRepository = loanRepository;
        this.strategyFactory = new StrategyFactory();
    }

    public PortfolioSimulationResult simulate(PortfolioSimulationRequest request) {
        List<Loan> loans = loanRepository.findAllById(request.getLoanIds());

        OverpaymentStrategy strategy = strategyFactory.getStrategy(
                request.getStrategyType(),
                request.getPriorityLoanOrder()
        );

        Map<Long, LoanState> statesWith = initStates(loans);
        Map<Long, LoanState> statesBaseline = initStates(loans);

        Map<Long, BigDecimal> baseInstallments = calcBaseInstallments(loans);

        BigDecimal totalInterestWithout = BigDecimal.ZERO;
        BigDecimal totalInterestWith = BigDecimal.ZERO;

        List<MonthlyPortfolioPoint> monthlyPoints = new ArrayList<>();

        int month = 0;
        boolean allPaidWith = false;

        while (!allPaidWith && month < 2000) {
            month++;

            totalInterestWithout = totalInterestWithout.add(
                    simulateOneMonthWithoutOverpayment(loans, statesBaseline, baseInstallments)
            );

            BigDecimal monthlyBudget = BigDecimal.ZERO;
            if (request.getStartMonth() == null || month >= request.getStartMonth()) {
                monthlyBudget = Optional.ofNullable(request.getOverpaymentBudget())
                        .orElse(BigDecimal.ZERO);
            }

            Map<Long, BigDecimal> overpayments =
                    strategy.allocateOverpayment(loans, statesWith, monthlyBudget, month);

            totalInterestWith = totalInterestWith.add(
                    simulateOneMonthWithOverpayment(loans, statesWith, baseInstallments, overpayments)
            );

            allPaidWith = statesWith.values().stream()
                    .allMatch(s -> s.getRemainingPrincipal().compareTo(BigDecimal.ZERO) <= 0);

            MonthlyPortfolioPoint point = new MonthlyPortfolioPoint();
            point.setMonthIndex(month);
            BigDecimal totalPrincipalRemaining = BigDecimal.ZERO;
            Map<Long, BigDecimal> perLoan = new HashMap<>();
            for (Loan loan : loans) {
                BigDecimal rem = statesWith.get(loan.getId()).getRemainingPrincipal();
                perLoan.put(loan.getId(), rem);
                totalPrincipalRemaining = totalPrincipalRemaining.add(rem);
            }
            point.setTotalPrincipalRemaining(totalPrincipalRemaining);
            point.setPrincipalPerLoan(perLoan);
            monthlyPoints.add(point);
        }

        int monthsWith = month;
        int monthsWithout = month;

        PortfolioSimulationResult result = new PortfolioSimulationResult();
        result.setTotalInterestWithoutOverpayment(totalInterestWithout);
        result.setTotalInterestWithOverpayment(totalInterestWith);
        result.setMonthsWithoutOverpayment(monthsWithout);
        result.setMonthsWithOverpayment(monthsWith);
        result.setSavingsOnInterest(totalInterestWithout.subtract(totalInterestWith));
        result.setMonthsShorter(monthsWithout - monthsWith);
        result.setMonthlyPoints(monthlyPoints);

        return result;
    }

    private Map<Long, LoanState> initStates(List<Loan> loans) {
        Map<Long, LoanState> map = new HashMap<>();
        for (Loan loan : loans) {
            map.put(loan.getId(), new LoanState(loan.getPrincipal()));
        }
        return map;
    }

    private Map<Long, BigDecimal> calcBaseInstallments(List<Loan> loans) {
        Map<Long, BigDecimal> map = new HashMap<>();
        for (Loan loan : loans) {
            BigDecimal rMonthly = loan.getAnnualInterestRate()
                    .divide(BigDecimal.valueOf(12 * 100.0), 10, RoundingMode.HALF_UP);
            BigDecimal installment = calcAnnuityInstallment(
                    loan.getPrincipal(),
                    rMonthly,
                    loan.getTermInMonths()
            );
            map.put(loan.getId(), installment);
        }
        return map;
    }

    private BigDecimal calcAnnuityInstallment(BigDecimal principal, BigDecimal r, int n) {
        if (r.compareTo(BigDecimal.ZERO) == 0) {
            return principal.divide(BigDecimal.valueOf(n), 2, RoundingMode.HALF_UP);
        }
        BigDecimal onePlusR = BigDecimal.ONE.add(r);
        BigDecimal numerator = principal.multiply(r).multiply(onePlusR.pow(n));
        BigDecimal denominator = onePlusR.pow(n).subtract(BigDecimal.ONE);
        return numerator.divide(denominator, 2, RoundingMode.HALF_UP);
    }

    private BigDecimal simulateOneMonthWithoutOverpayment(
            List<Loan> loans,
            Map<Long, LoanState> states,
            Map<Long, BigDecimal> baseInstallments
    ) {
        BigDecimal totalInterest = BigDecimal.ZERO;

        for (Loan loan : loans) {
            LoanState state = states.get(loan.getId());
            if (state.getRemainingPrincipal().compareTo(BigDecimal.ZERO) <= 0) continue;

            BigDecimal rMonthly = loan.getAnnualInterestRate()
                    .divide(BigDecimal.valueOf(12 * 100.0), 10, RoundingMode.HALF_UP);
            BigDecimal balance = state.getRemainingPrincipal();
            BigDecimal interest = balance.multiply(rMonthly).setScale(2, RoundingMode.HALF_UP);

            BigDecimal installment = baseInstallments.get(loan.getId());
            BigDecimal principalPart = installment.subtract(interest);
            if (principalPart.compareTo(balance) > 0) {
                principalPart = balance;
            }

            state.setRemainingPrincipal(balance.subtract(principalPart));
            state.incrementMonthsPaid();

            totalInterest = totalInterest.add(interest);
        }
        return totalInterest;
    }

    private BigDecimal simulateOneMonthWithOverpayment(
            List<Loan> loans,
            Map<Long, LoanState> states,
            Map<Long, BigDecimal> baseInstallments,
            Map<Long, BigDecimal> overpayments
    ) {
        BigDecimal totalInterest = BigDecimal.ZERO;

        for (Loan loan : loans) {
            LoanState state = states.get(loan.getId());
            if (state.getRemainingPrincipal().compareTo(BigDecimal.ZERO) <= 0) continue;

            BigDecimal rMonthly = loan.getAnnualInterestRate()
                    .divide(BigDecimal.valueOf(12 * 100.0), 10, RoundingMode.HALF_UP);
            BigDecimal balance = state.getRemainingPrincipal();
            BigDecimal interest = balance.multiply(rMonthly).setScale(2, RoundingMode.HALF_UP);

            BigDecimal installment = baseInstallments.get(loan.getId());
            BigDecimal extra = overpayments.getOrDefault(loan.getId(), BigDecimal.ZERO);

            BigDecimal totalPayment = installment.add(extra);
            BigDecimal principalPart = totalPayment.subtract(interest);
            if (principalPart.compareTo(balance) > 0) {
                principalPart = balance;
            }

            state.setRemainingPrincipal(balance.subtract(principalPart));
            state.incrementMonthsPaid();

            totalInterest = totalInterest.add(interest);
        }

        return totalInterest;
    }
}
