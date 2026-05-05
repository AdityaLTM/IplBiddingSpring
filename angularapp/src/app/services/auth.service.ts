import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class AuthService {
  public baseUrl = 'http://10.80.1.4:8080/api';

  constructor(private http: HttpClient) {}

  register(username: string, password: string, role: string): Observable<any> {
    return this.http.post(`${this.baseUrl}/user/register`, { username, password, role });
  }

  login(username: string, password: string, role: string): Observable<any> {
    return this.http.post(`${this.baseUrl}/user/login`, { username, password, role });
  }

  isLoggedIn(): boolean {
    return !!localStorage.getItem('role');
  }

  logout(): void {
    localStorage.clear();
  }

  isAdmin(): boolean {
    return localStorage.getItem('role') === 'ADMIN';
  }

  isOrganizer(): boolean {
    return localStorage.getItem('role') === 'ORGANIZER';
  }
}
