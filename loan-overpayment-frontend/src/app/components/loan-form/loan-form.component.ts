import { Component, EventEmitter, Output } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Loan, LoanService } from '../../services/loan.service';

@Component({
  selector: 'app-loan-form',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './loan-form.component.html'
})
export class LoanFormComponent {

  @Output() created = new EventEmitter<void>();

  model: Loan = {
    name: '',
    principal: 100000,
    annualInterestRate: 8.0,
    termInMonths: 240,
    installmentType: 'EQUAL'
  };

  saving = false;

  constructor(private loanService: LoanService) {}

  submit() {
    this.saving = true;
    this.loanService.create(this.model).subscribe(() => {
      this.saving = false;
      this.created.emit();
      this.model = {
        name: '',
        principal: 100000,
        annualInterestRate: 8.0,
        termInMonths: 240,
        installmentType: 'EQUAL'
      };
    });
  }
}
