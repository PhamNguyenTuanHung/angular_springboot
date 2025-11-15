import { Component, OnInit } from '@angular/core';
import { ProductService, Product } from 'src/app/product/services/product.service';
import {RouterLink} from "@angular/router";
import {CommonModule, NgOptimizedImage} from "@angular/common";

@Component({
  selector: 'app-home',
  templateUrl: './home.component.html',
  standalone: true,
  styleUrls: ['./home.component.css'],

  imports: [
    RouterLink,
    CommonModule,
    NgOptimizedImage
  ]
})
export class HomeComponent implements OnInit {
  products: Product[] = [];

  constructor(private productService: ProductService) { }

  ngOnInit() {
    this.productService.getAll().subscribe((res: any) => {
      this.products = res.data;
    });
  }
}
