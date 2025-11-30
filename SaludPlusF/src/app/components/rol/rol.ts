import { Component } from '@angular/core';
import { ActivatedRoute, RouterOutlet, RouterLink } from '@angular/router';
import { MatButtonModule } from '@angular/material/button';
import { RolList } from './rol-list/rol-list';

@Component({
  selector: 'app-rol',  
  standalone: true,                    
  imports: [
    RouterOutlet,
    MatButtonModule,
    RolList                                  
  ],
  templateUrl: './rol.html',
  styleUrl: './rol.css',
})
export class Rol {                           
  constructor(public route: ActivatedRoute) {}
}
