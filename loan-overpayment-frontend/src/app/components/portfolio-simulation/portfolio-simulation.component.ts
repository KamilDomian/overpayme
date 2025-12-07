import { Component, OnInit } from '@angular/core';
import { NgFor, NgIf } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Loan, LoanService } from '../../services/loan.service';
import {
  PortfolioSimulationRequest,
  PortfolioSimulationResult,
  PortfolioSimulationService,
  StrategyType
} from '../../services/portfolio-simulation.service';

@Component({
  selector: 'app-portfolio-simulation',
  standalone: true,
  imports: [NgFor, NgIf, FormsModule],
  templateUrl: './portfolio-simulation.component.html'
})
export class PortfolioSimulationComponent implements OnInit {

  loans: Loan[] = [];
  selectedLoanIds: number[] = [];
  strategy: StrategyType = 'SINGLE_LOAN_FIXED_MONTHLY';
  overpaymentBudget = 100;
  startMonth = 1;

  result?: PortfolioSimulationResult;
  loading = false;

  constructor(
    private loanService: LoanService,
    private simService: PortfolioSimulationService
  ) {}

  ngOnInit(): void {
    this.loanService.getAll().subscribe(loans => {
      this.loans = loans;
      if (loans.length > 0) {
        this.selectedLoanIds = [loans[0].id!] as number[];
      }
    });
  }

  toggleLoanSelection(id: number) {
    if (this.selectedLoanIds.includes(id)) {
      this.selectedLoanIds = this.selectedLoanIds.filter(x => x !== id);
    } else {
      this.selectedLoanIds.push(id);
    }
  }

  runSimulation() {
    if (this.selectedLoanIds.length === 0) {
      alert('Wybierz przynajmniej jeden kredyt.');
      return;
    }

    const req: PortfolioSimulationRequest = {
      loanIds: this.selectedLoanIds,
      strategyType: this.strategy,
      overpaymentBudget: this.overpaymentBudget,
      startMonth: this.startMonth,
      priorityLoanOrder: this.selectedLoanIds
    };

    this.loading = true;
    this.simService.simulate(req).subscribe(res => {
      this.result = res;
      this.loading = false;
    });
  }
}
