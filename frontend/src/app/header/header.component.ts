import { Component, OnInit } from '@angular/core';
import { AuthService } from 'src/app/auth/services/auth.service';
import { UserDetails, UserService } from '../user/services/user.service';
import {CommonModule} from "@angular/common";
import {CartComponent} from "../cart/cart.component";
import {RouterLink} from "@angular/router";

@Component({
  selector: 'app-header',
  templateUrl: './header.component.html',
  standalone: true,
  imports: [
    CommonModule,
    CartComponent,
    RouterLink
  ],
  styleUrls: ['./header.component.css']
})
export class HeaderComponent implements OnInit {
  isLoggedIn = false;
  userDetails?: UserDetails;

  constructor(
    private authService: AuthService,
    private userService: UserService
  ) {}

  ngOnInit() {
    this.isLoggedIn = !!localStorage.getItem('access_token');
    this.authService.loggedIn.subscribe(
      (loggedIn) => {
      this.isLoggedIn = loggedIn;

      if (loggedIn) {
        const userId = localStorage.getItem('user_id');

        if (userId) {
          this.userService.getUserDetails(userId).subscribe(
            (response: any) => {
              this.userDetails = response;
            },
            (error: any) => {
              console.error('Error fetching user details:', error);
            }
          );
        }
      } else {
        this.userDetails = undefined;
      }
    });

    const userId = localStorage.getItem('user_id');

    if (userId) {

      this.userService.getUserDetails(userId.toString()).subscribe(
        (response: any) => {
          this.userDetails = response;
        },
        (error: any) => {
          console.error('Error fetching user details:', error);
        }
      );
    }
  }

  logout() {
    localStorage.removeItem('access_token');
    this.isLoggedIn = false;
  }
}
