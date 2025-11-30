import { Component } from '@angular/core';
import { ActivatedRoute, RouterOutlet, RouterLink } from '@angular/router';
import { MatButtonModule } from '@angular/material/button';
import { NotificacionesList } from './notificaciones-list/notificaciones-list';

@Component({
  selector: 'app-notificaciones',
  standalone: true,                      
  imports: [
    RouterOutlet,                         
    MatButtonModule,
    NotificacionesList
  ],
  templateUrl: './notificaciones.html',
  styleUrl: './notificaciones.css',
})
export class Notificaciones {
  constructor(public route: ActivatedRoute) {}
}
