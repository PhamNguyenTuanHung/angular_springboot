import {Injectable, EventEmitter} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {Observable} from 'rxjs';
import {tap} from 'rxjs/operators';
import {UserDetails} from "../../user/services/user.service";


export interface LoginResponse {
  code: number;
  message: string;
  data: {
    accessToken:string,
    user: UserDetails,
    refreshToken:string
  };
}

@Injectable({
  providedIn: 'root'
})
export class AuthService {
  private apiUrl = 'http://localhost:8080/api/v1/auth';

  loggedIn = new EventEmitter<boolean>();

  constructor(private http: HttpClient) {
  }

  login(username: string, password: string): Observable<LoginResponse> {
    return this.http.post<LoginResponse>(`${this.apiUrl}/login`,
      {username, password}).pipe(
      tap((response) => {
        console.log('[Interceptor] Login response:', response);
        localStorage.setItem('access_token', response.data.accessToken);
        localStorage.setItem('refresh_token', response.data.refreshToken);
        localStorage.setItem('user_id', response.data.user.id);
        localStorage.setItem('role',response.data.user.role);
        console.log(response);
        this.loggedIn.emit(true);
      })
    );
  }

  register(username: string,
           password: string,
           dob: string,
           firstname: string,
           lastname: string): Observable<any> {
    return this.http.post(`${this.apiUrl}/register`,
      {username, password, dob, firstname, lastname});
  }

  refreshToken(refreshToken: string) :Observable<any> {
    return this.http.post(`${this.apiUrl}/refresh`,{token:refreshToken});
  }
}
