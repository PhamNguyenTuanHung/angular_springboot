import {Routes} from '@angular/router';
import {HomeComponent} from './home/home.component';
import {LoginComponent} from './auth/login/login.component';
import {RegisterComponent} from './auth/register/register.component';
import {CartComponent} from './cart/cart.component';
import {CheckoutComponent} from './checkout/checkout.component';
import {ProductComponent} from './product/product.component';
import {UserComponent} from './user/user.component';
import {PaymentComponent} from './payment/payment.component';
import {OrderComponent} from './order/order.component';
import {ChatComponent} from "./chat/user/chat.component";

export const routes: Routes = [
  {path: '', component: HomeComponent},
  {path: 'login', component: LoginComponent},
  {path: 'register', component: RegisterComponent},
  {path: 'products/:id', component: ProductComponent},
  {path: 'cart', component: CartComponent},
  {path: 'checkout', component: CheckoutComponent},
  {path: 'user', component: UserComponent},
  {path: 'payment', component: PaymentComponent},
  {path: 'order', component: OrderComponent},
  {path: 'chat', component: ChatComponent}
];
