import { Component, OnInit, ChangeDetectorRef } from '@angular/core';
import {ActivatedRoute, Router} from '@angular/router';
import { catchError } from 'rxjs/operators';
import { EMPTY } from 'rxjs';
import {FormsModule} from "@angular/forms";
import {CommonModule, NgOptimizedImage} from "@angular/common";
import {CartService} from "../cart/services/cart.service";
import {Product, ProductService} from "./services/product.service";

@Component({
  selector: 'app-product',
  templateUrl: './product.component.html',
  standalone: true,
  imports: [
    FormsModule,
    CommonModule,
    NgOptimizedImage
  ],
  styleUrls: ['./product.component.css']
})
export class ProductComponent implements OnInit {
  product: Product | null = null;
  selectedQuantity: number = 1;

  constructor(
    private route: ActivatedRoute,
    private productService: ProductService,
    private cartService: CartService,
    private cdRef: ChangeDetectorRef,
  ) {}

  ngOnInit() {
    const productId = this.route.snapshot.params['id'];
    this.productService.getProductById(productId)
      .pipe(
        catchError(err => {
          console.error('Error fetching product details:', err);
          return EMPTY;
        })
      )
      .subscribe(res => this.product = res.data);
  }

  addToCart(productId: number, quantity: number) {
    this.cartService.addToCart(productId, quantity).subscribe({
      next: () => {
        alert('Product added to cart.');
        this.cartService.getCartItemsCount().subscribe(quantity => {
          this.cartService.updateCartItemCount(quantity);
        });
      },
      error: (err) => console.error(err)
    });
  }
}
