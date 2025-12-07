import { Routes } from '@angular/router';
import { LoanListComponent } from './components/loan-list/loan-list.component';
import { PortfolioSimulationComponent } from './components/portfolio-simulation/portfolio-simulation.component';

export const routes: Routes = [
  { path: '', component: LoanListComponent },
  { path: 'portfolio', component: PortfolioSimulationComponent },
  { path: '**', redirectTo: '' }
];
