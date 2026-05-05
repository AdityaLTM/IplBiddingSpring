import { Component, OnInit } from '@angular/core';
import { Router, NavigationEnd } from '@angular/router';
import { AuthService } from '../services/auth.service';
import { filter } from 'rxjs/operators';

@Component({
  selector: 'app-navbar',
  templateUrl: './navbar.component.html',
  styleUrls: ['./navbar.component.css']
})
export class NavbarComponent implements OnInit {
  isLoggedIn = false;
  isAdmin = false;
  isOrganizer = false;

  constructor(private authService: AuthService, private router: Router) {}

  ngOnInit(): void {
    this.updateState();
    this.router.events.pipe(filter(e => e instanceof NavigationEnd)).subscribe(() => this.updateState());
  }

  updateState(): void {
    this.isLoggedIn = this.authService.isLoggedIn();
    this.isAdmin = this.authService.isAdmin();
    this.isOrganizer = this.authService.isOrganizer();
  }

  logout(): void {
    this.authService.logout();
    this.updateState();
    this.router.navigate(['/login']);
  }
}
