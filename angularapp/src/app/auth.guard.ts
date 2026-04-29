import { Injectable } from '@angular/core';
import { ActivatedRouteSnapshot, CanActivate, Router } from '@angular/router';
import { AuthService } from './services/auth.service';

@Injectable({ providedIn: 'root' })
export class AuthGuard implements CanActivate {
  constructor(private authService: AuthService, private router: Router) {}

  canActivate(route: ActivatedRouteSnapshot): boolean {
    if (!this.authService.isLoggedIn()) {
      this.router.navigate(['/login']);
      return false;
    }
    const path = route.url[0]?.path;
    if (path === 'admin' && !this.authService.isAdmin()) {
      this.router.navigate(['/error']);
      return false;
    }
    if (path === 'organizer' && !this.authService.isOrganizer()) {
      this.router.navigate(['/error']);
      return false;
    }
    return true;
  }
}
