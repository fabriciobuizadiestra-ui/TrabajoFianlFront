import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';

import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MatTooltipModule } from '@angular/material/tooltip';

import { CitaPresencial } from '../../../models/cita-presencial';
import { CitaPresencialService } from '../../../services/cita-presencial-service';

@Component({
  selector: 'app-cita-presencial-list',
  standalone: true,
  imports: [
    CommonModule, RouterLink,
    MatTableModule, MatIconModule, MatButtonModule, MatTooltipModule
  ],
  templateUrl: './cita-presencial-list.html',
  styleUrl: './cita-presencial-list.css'
})
export class CitaPresencialList implements OnInit {
  
  dataSource: MatTableDataSource<CitaPresencial> = new MatTableDataSource();
  
  // 👇 ESTOS NOMBRES DEBEN COINCIDIR CON EL HTML DE ABAJO 👇
  displayedColumns: string[] = [
    'idCita', 
    'direccion', 
    'consultorio', 
    'piso', 
    'latitud', 
    'longitud', 
    'ambulancia', 
    'editar', 
    'eliminar'
  ];

  constructor(private cs: CitaPresencialService) {}

  ngOnInit(): void {
    this.cs.list().subscribe((data) => {
      this.dataSource = new MatTableDataSource(data);
    });

    // Si usas un Subject para actualizar, suscríbete aquí también
    this.cs.getList().subscribe((data) => {
      this.dataSource = new MatTableDataSource(data);
    });
  }

  eliminar(id: number) {
    this.cs.delete(id).subscribe(() => {
      this.cs.list().subscribe((data) => {
        this.cs.setList(data);
      });
    });
  }
}