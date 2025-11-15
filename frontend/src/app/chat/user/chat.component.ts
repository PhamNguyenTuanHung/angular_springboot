import { Component, OnInit, OnDestroy } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Subscription } from 'rxjs';
import {ChatMessage, ChatService, User} from "../services/chat.service";

@Component({
  selector: 'app-chat',
  templateUrl: './chat.component.html',
  styleUrls: ['./chat.component.css'],
  imports: [FormsModule]
})
export class ChatComponent implements OnInit, OnDestroy {
  users: User[] = [];
  messages: ChatMessage[] = [];
  newMessage: string = '';
  senderId: string | null = null;
  receiverId: string = '';
  status: string = 'Disconnected';

  private messagesSub?: Subscription;

  constructor(private chatService: ChatService) {}

  ngOnInit() {
    this.chatService.getUsers().subscribe(res => this.users = res);
    this.senderId = localStorage.getItem('user_id') || 'user-test';
  }


  selectUserById(userId: string) {
    const selectedUser = this.users.find(u => u.id === userId);
    if (!selectedUser) return;

    this.receiverId = selectedUser.id!;
    this.messages = [];
    this.status = 'Connecting...';


    this.chatService.getHistory(this.senderId!, this.receiverId)
      .subscribe(history => {
        this.messages = history;
      });


    this.chatService.connect(this.senderId!, this.receiverId);
    this.status = 'Connected';


    this.messagesSub?.unsubscribe();


    this.messagesSub = this.chatService.getMessages()
      .subscribe(msg => {
        if ((msg.senderId === this.receiverId && msg.receiverId === this.senderId) ||
          (msg.senderId === this.senderId && msg.receiverId === this.receiverId)) {
          this.messages.push(msg);
        }
      });
  }

  sendMessage() {
    if (!this.newMessage.trim() || !this.senderId || !this.receiverId) return;

    this.chatService.sendMessage(this.newMessage, this.senderId, this.receiverId);
    this.newMessage = '';
  }

  ngOnDestroy() {
    this.messagesSub?.unsubscribe();
  }
}
