import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { MatTooltipModule } from '@angular/material/tooltip';
import { RouterLink } from '@angular/router';
import { CitaMedica } from '../../../models/cita-medica';
import { CitaMedicaService } from '../../../services/cita-medica-service.ts';

@Component({
  selector: 'app-cita-medica-list',
  standalone: true,
  imports: [
    CommonModule, RouterLink,
    MatTableModule, MatIconModule, MatButtonModule, MatTooltipModule
  ],
  templateUrl: './cita-medica-list.html',
  styleUrl: './cita-medica-list.css',
})
export class CitaMedicaList implements OnInit {
  
  dataSource: MatTableDataSource<CitaMedica> = new MatTableDataSource();
  
  displayedColumns: string[] = [
    'idCita', 
    'fecha', 
    'hora', 
    'tipo', 
    'estado', 
    'idUsuario', // Mostramos el ID del paciente
    'acciones'
  ];

  constructor(private cms: CitaMedicaService) {}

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
