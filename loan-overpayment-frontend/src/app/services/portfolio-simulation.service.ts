import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';

export type StrategyType =
  | 'SINGLE_LOAN_FIXED_MONTHLY'
  | 'SINGLE_LOAN_LUMP_SUM'
  | 'PORTFOLIO_AVALANCHE'
  | 'PORTFOLIO_SNOWBALL'
  | 'PORTFOLIO_CUSTOM_PRIORITY';

export interface PortfolioSimulationRequest {
  loanIds: number[];
  strategyType: StrategyType;
  overpaymentBudget: number;
  startMonth: number;
  priorityLoanOrder?: number[];
}

export interface MonthlyPortfolioPoint {
  monthIndex: number;
  totalPrincipalRemaining: number;
  principalPerLoan: { [loanId: string]: number };
}

export interface PortfolioSimulationResult {
  totalInterestWithoutOverpayment: number;
  totalInterestWithOverpayment: number;
  monthsWithoutOverpayment: number;
  monthsWithOverpayment: number;
  savingsOnInterest: number;
  monthsShorter: number;
  monthlyPoints: MonthlyPortfolioPoint[];
}

@Injectable({ providedIn: 'root' })
export class PortfolioSimulationService {

  private baseUrl = `${environment.apiBaseUrl}/api/portfolio-simulations`;

  constructor(private http: HttpClient) {}

  simulate(req: PortfolioSimulationRequest): Observable<PortfolioSimulationResult> {
    return this.http.post<PortfolioSimulationResult>(this.baseUrl, req);
  }
}
