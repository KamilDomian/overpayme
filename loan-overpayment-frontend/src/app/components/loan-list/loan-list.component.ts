import { Component, OnInit } from '@angular/core';
import { AsyncPipe, CommonModule, NgFor, NgIf } from '@angular/common';
import { RouterLink } from '@angular/router';
import { Loan, LoanService } from '../../services/loan.service';
import { LoanFormComponent } from '../loan-form/loan-form.component';

@Component({
  selector: 'app-loan-list',
  standalone: true,
  imports: [CommonModule, NgFor, NgIf, RouterLink, LoanFormComponent],
  templateUrl: './loan-list.component.html'
})
export class LoanListComponent implements OnInit {

  loans: Loan[] = [];
  loading = false;

  constructor(private loanService: LoanService) {}

  ngOnInit(): void {
    this.loadLoans();
  }

  loadLoans() {
    this.loading = true;
    this.loanService.getAll().subscribe({
      next: loans => {
        this.loans = loans;
        this.loading = false;
      },
      error: err => {
        console.error('Nie udało się pobrać kredytów', err);
        this.loading = false;
        this.loans = [];
      }
    });
  }

  onLoanCreated() {
    this.loadLoans();
  }

  deleteLoan(id?: number) {
    if (!id) return;
    if (!confirm('Usunąć kredyt?')) return;
    this.loanService.delete(id).subscribe(() => this.loadLoans());
  }
}
