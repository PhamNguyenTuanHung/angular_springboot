import { Component, OnInit } from '@angular/core';
import {RouterLink} from "@angular/router";
import {CartItem, CartService} from "./services/cart.service";

@Component({
  selector: 'app-cart',
  templateUrl: './cart.component.html',
  standalone: true,
  imports: [RouterLink],
  styleUrls: ['./cart.component.css']
})
export class CartComponent implements OnInit {
  cartItems: CartItem[] = [];
  numberOfItemsInCart = 0;

  constructor(private cartService: CartService) {}

  ngOnInit() {
    this.loadCartItems();

    // Subscribe để tự động update tổng số lượng
    this.cartService.cartCount$.subscribe(count => {
      this.numberOfItemsInCart = count;
    });
  }

  loadCartItems() {
    this.cartService.getCartItems().subscribe({
      next: (res: any) => {
        this.cartItems = res.data.cartItems;
        this.updateCartCount();
      },
      error: (err) => console.error(err)
    });
  }

  // Tăng số lượng
  increment(item: CartItem) {
    const newQty = item.quantity + 1;
    this.cartService.updateCartItem(item.productId, newQty).subscribe({
      next: () => {
        item.quantity = newQty;
        this.updateCartCount();
      }
    });
  }

  // Giảm số lượng
  decrement(item: CartItem) {
    if (item.quantity <= 1) return;
    const newQty = item.quantity - 1;
    this.cartService.updateCartItem(item.productId, newQty).subscribe({
      next: () => {
        item.quantity = newQty;
        this.updateCartCount();
      }
    });
  }

  // Xóa sản phẩm
  removeItem(item: CartItem) {
    this.cartService.removeCartItem(item.productId).subscribe({
      next: () => {
        this.cartItems = this.cartItems.filter(i => i.productId !== item.productId);
        this.updateCartCount();
      }
    });
  }

  // Cập nhật tổng số lượng
  updateCartCount() {
    const total = this.cartItems.reduce((sum, i) => sum + i.quantity, 0);
    this.cartService.updateCartItemCount(total  );
  }
}

