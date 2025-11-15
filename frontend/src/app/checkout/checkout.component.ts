import { Component, OnInit } from '@angular/core';
import {CommonModule} from "@angular/common";
import {RouterLink} from "@angular/router";
import {CartItem, CartService} from "../cart/services/cart.service";

@Component({
  selector: 'app-checkout',
  templateUrl: './checkout.component.html',
  standalone: true,
  imports: [RouterLink,
    CommonModule
  ],
  styleUrls: ['./checkout.component.css']
})
export class CheckoutComponent implements OnInit {
  cartItems: any[] = [];
  totalPrice: number = 0;

  constructor(private cartService: CartService) {}

  ngOnInit() {
    console.log('Checkout component initialized.');

    const userId = localStorage.getItem('user_id');
    const jwt = localStorage.getItem('access_token');

    if (userId && jwt) {
      console.log('User ID number:', userId);

      this.cartService.getCartItems().subscribe(
        (cart: any) => {
          console.log('Received cart data:', cart);
          this.cartItems = cart.data.cartItems.map((item: any) => ({
            productId: item.productId,
            productName: item.productName,
            price: item.price,
            quantity: item.quantity,
            subTotal: item.subTotal,
            imgUrl: item.imageUrl
          }));
          this.totalPrice = cart.data.totalPrice;
        },
        (error: any) => {
          console.error('Error fetching cart items:', error);
        }
      );
    } else {
      console.error('User ID or JWT token not found in local storage.');
    }
  }

  removeCartItem(productId: number) {
    const userId = localStorage.getItem('user_id');

    if (userId) {
      this.cartService.removeCartItem(productId).subscribe(
        (updatedCartItems: CartItem[]) => {
          this.cartItems = updatedCartItems;
          window.location.reload();
        },
        (error: any) => {
          console.error('Error removing cart item:', error);
        }
      );
    }
  }
}
