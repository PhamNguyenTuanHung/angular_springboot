import {Component, OnInit} from '@angular/core';
import {FormsModule} from "@angular/forms";
import {UserDetails, UserService} from "./services/user.service";

@Component({
  selector: 'app-user',
  templateUrl: './user.component.html',
  standalone: true,
  imports: [
    FormsModule
  ],
  styleUrls: ['./user.component.css']
})


export class UserComponent implements OnInit {

  userDetails: UserDetails = {id: '-1', name: '', role: '', dob: ''};

  constructor(private userService: UserService) {
  }

  ngOnInit(): void {
    const userId = localStorage.getItem('user_id');
    if (userId) {
      this.userService.getUserDetails(userId).subscribe({
        next: (response) => {
          this.userDetails = response;
        },
        error: (err) => console.error(err)
      });
    }
  }

  updateUser(): void {
    const userId = localStorage.getItem('user_id');
    if (userId) {
      this.userService.updateUser(userId, this.userDetails).subscribe({
        next: (res) => {
          this.userDetails = res;
          alert('Updated successfully! Please relogin.');
        },
        error: (err) => console.error(err)
      });
    }
  }

}
