import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { MatTooltipModule } from '@angular/material/tooltip';
import { RouterLink } from '@angular/router';
import { Notificaciones } from '../../../models/notificaciones';
import { NotificacionesServices } from '../../../services/notificaciones-services';

@Component({
  selector: 'app-notificaciones-list',
  standalone: true,
  imports: [
    CommonModule, RouterLink,
    MatTableModule, MatIconModule, MatButtonModule, MatTooltipModule
  ],
  templateUrl: './notificaciones-list.html',
  styleUrl: './notificaciones-list.css',
})
export class NotificacionesList implements OnInit {
  
  dataSource: MatTableDataSource<Notificaciones> = new MatTableDataSource();
  
  displayedColumns: string[] = [
    'idNotificacion', 
    'titulo', 
    'mensaje', 
    'fechaEnvio', 
    'leido', 
    'idUsuario', // Mostramos el ID del paciente
  ];

  constructor(private cms: NotificacionesServices) {}

  ngOnInit(): void {
    this.cms.list().subscribe((data) => {
      this.dataSource = new MatTableDataSource(data);
    });

    this.cms.getList().subscribe((data) => {
      this.dataSource = new MatTableDataSource(data);
    });
  }

   eliminar(id: number) {
    this.cms.delete(id).subscribe(() => {
      this.cms.list().subscribe((data) => {
        this.cms.setList(data);
      });
    });
  }
}
