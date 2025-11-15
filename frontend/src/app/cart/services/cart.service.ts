import {Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';
import {BehaviorSubject, Observable} from 'rxjs';

export interface CartItem {
  imageUrl: any;
  productId: number;
  productName: string;
  quantity: number;
  price: number;
  subTotal: number;
}

@Injectable({
  providedIn: 'root'
})
export class CartService {
  private baseApiUrl = 'http://localhost:8080/api/v1/cart';

  private cartCount = new BehaviorSubject<number>(0);
  cartCount$ = this.cartCount.asObservable();

  constructor(private http: HttpClient) {
  }

  addToCart(productId: number, quantity: number): Observable<any> {
    return this.http.post<any>(`${this.baseApiUrl}/items`, {productId, quantity});
  }

  getCartItemsCount(): Observable<number> {
    return this.http.get<number>(`${this.baseApiUrl}/count`);
  }

  getCartItems(): Observable<any> {
    return this.http.get<any>(this.baseApiUrl);
  }

  removeCartItem(productId: number): Observable<any> {
    return this.http.delete<any>(`${this.baseApiUrl}/items`, {
      body: { productId }
    });
  }

  updateCartItem(productId: number, quantity: number): Observable<any> {
    return this.http.put<any>(`${this.baseApiUrl}/items`, { productId, quantity });
  }

  updateCartItemCount(quantity: number) {
    this.cartCount.next(quantity);
  }
}

