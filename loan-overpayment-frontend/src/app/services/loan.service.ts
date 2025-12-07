import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../environments/environment';

export interface Loan {
  id?: number;
  name: string;
  principal: number;
  annualInterestRate: number;
  termInMonths: number;
  installmentType: 'EQUAL' | 'DECREASING';
  startDate?: string;
  initialFees?: number;
}

@Injectable({ providedIn: 'root' })
export class LoanService {

  private baseUrl = `${environment.apiBaseUrl}/api/loans`;

  constructor(private http: HttpClient) {}

  getAll(): Observable<Loan[]> {
    return this.http.get<Loan[]>(this.baseUrl);
  }

  create(loan: Loan): Observable<Loan> {
    return this.http.post<Loan>(this.baseUrl, loan);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }
}
