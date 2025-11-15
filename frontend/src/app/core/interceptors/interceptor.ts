import { Injectable } from '@angular/core';
import {
  HttpInterceptor,
  HttpRequest,
  HttpHandler,
  HttpEvent,
  HttpErrorResponse
} from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError, switchMap, tap } from 'rxjs/operators';
import { Router } from '@angular/router';
import { AuthService } from "../../auth/services/auth.service";

@Injectable()
export class AuthInterceptor implements HttpInterceptor {

  constructor(private authService: AuthService, private router: Router) {}

  intercept(req: HttpRequest<any>, next: HttpHandler): Observable<HttpEvent<any>> {
    // Bỏ qua login và refresh
    if (req.url.includes('/auth/login') || req.url.includes('/auth/refresh')) {
      return next.handle(req);
    }

    const token = localStorage.getItem('access_token');
    let authReq = req;

    if (token) {
      authReq = req.clone({
        setHeaders: { Authorization: `Bearer ${token}` }
      });
    }

    return next.handle(authReq).pipe(
      catchError((err: HttpErrorResponse) => {
        if (err.status === 401) {
          const refreshToken = localStorage.getItem('refresh_token');
          if (refreshToken) {
            return this.authService.refreshToken(refreshToken).pipe(
              switchMap((res: any) => {
                if (res && res.accessToken) {
                  localStorage.setItem('access_token', res.accessToken);
                  const retryReq = req.clone({
                    setHeaders: { Authorization: `Bearer ${res.accessToken}` }
                  });
                  return next.handle(retryReq);
                } else {
                  this.handleLogout();
                  return throwError(() => err);
                }
              }),
              catchError(() => {
                this.handleLogout();
                return throwError(() => err);
              })
            );
          } else {
            this.handleLogout();
          }
        }
        return throwError(() => err);
      })
    );
  }


  private handleLogout() {
    localStorage.removeItem('access_token');
    localStorage.removeItem('refresh_token');
    this.router.navigate(['/login']);
  }
}
