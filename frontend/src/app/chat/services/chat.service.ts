import {Injectable} from '@angular/core';
import {Client, IMessage} from '@stomp/stompjs';
import {Subject, Observable} from 'rxjs';
// @ts-ignore
import SockJS from 'sockjs-client/dist/sockjs';
import {HttpClient} from "@angular/common/http";

export interface ChatMessage {
  sessionId: string | null;
  senderId: string;
  receiverId: string | null;
  content: string;
}

export interface User{
  id: string | null;
  name: string | null;
  role: string;
  dob: string | undefined;
}


@Injectable({providedIn: 'root'})
export class ChatService {
  private stompClient!: Client;
  private messagesSubject = new Subject<ChatMessage>();
  private sessionId: string | null = null;

  constructor(private http: HttpClient) {}

  // Tạo hoặc load session
  connect(senderId: string, receiverId: string) {
    if (!senderId || !receiverId) return;

    this.http.get<{ id: string }>(`http://localhost:8080/api/v1/chat/sessions`,
      { params: { senderId, receiverId }})
      .subscribe({
        next: (session) => {
          this.sessionId = session.id;
          this.startWebSocket();
        },
        error: (err) => console.error('Failed to create session:', err)
      });
  }

  private startWebSocket() {
    if (!this.sessionId) return;

    const socket = new SockJS('http://localhost:8080/ws-support');
    this.stompClient = new Client({
      webSocketFactory: () => socket as any,
      reconnectDelay: 5000,
    });

    this.stompClient.onConnect = () => {
      this.stompClient.subscribe(`/topic/session/${this.sessionId}`, (msg: IMessage) => {
        const chatMsg: ChatMessage = JSON.parse(msg.body);
        this.messagesSubject.next(chatMsg);
      });
    };

    this.stompClient.activate();
  }

  sendMessage(content: string, senderId: string, receiverId: string) {
    if (!this.sessionId) return;

    const msg: ChatMessage = { sessionId: this.sessionId, senderId, receiverId, content };
    this.stompClient.publish({ destination: '/app/chat.send', body: JSON.stringify(msg) });
  }

  getMessages(): Observable<ChatMessage> {
    return this.messagesSubject.asObservable();
  }

  getUsers(): Observable<User[]> {
    return this.http.get<User[]>(`http://localhost:8080/api/v1/user`);
  }

  getHistory(senderId: string, receiverId: string): Observable<ChatMessage[]> {
    return this.http.get<ChatMessage[]>('http://localhost:8080/api/v1/chat/history', {
      params: { senderId, receiverId }
    });
  }
}




