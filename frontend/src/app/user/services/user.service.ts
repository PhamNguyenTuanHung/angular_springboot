import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

export interface UserDetails {
  id: string;
  role:string;
  name: string;
  dob: string;
}

@Injectable({
  providedIn: 'root'
})
export class UserService {
  private baseUrl = 'http://localhost:8080/api/v1/users';

  constructor(private http: HttpClient) { }

  getUserDetails(userId: string): Observable<UserDetails> {
    const url = `${this.baseUrl}/${userId}`;
    return this.http.get<UserDetails>(url);
  }

  updateUser(userId: string, user: UserDetails): Observable<UserDetails> {
    const url = `${this.baseUrl}/update/${userId}`;
    return this.http.put<UserDetails>(url, user);
  }
}
