import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';

import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MatTooltipModule } from '@angular/material/tooltip';

import { EducacionSalud } from '../../../models/educacion-salud';
import { EducacionSaludService } from '../../../services/educacion-salud-service';

@Component({
  selector: 'app-educacion-salud-list',
  standalone: true,
  imports: [
    CommonModule, RouterLink,
    MatTableModule, MatIconModule, MatButtonModule, MatTooltipModule
  ],
  templateUrl: './educacion-salud-list.html',
  styleUrl: './educacion-salud-list.css',
})
export class EducacionSaludList implements OnInit {
  
  dataSource: MatTableDataSource<EducacionSalud> = new MatTableDataSource();

  // 👇 NOMBRES EXACTOS DE TU DTO
  displayedColumns: string[] = [
    'idEdu', 
    'tipo',
    'titulo', 
    'descripcion', 
    'fechaPublicacion', 
    'idOrganizacion', 
    'editar', 
    'eliminar'
  ];

  constructor(private esS: EducacionSaludService) {}

  ngOnInit(): void {
    this.esS.list().subscribe((data) => {
      this.dataSource = new MatTableDataSource(data);
    });

    this.esS.getList().subscribe((data) => {
      this.dataSource = new MatTableDataSource(data);
    });
  }

  eliminar(id: number) {
    this.esS.delete(id).subscribe(() => {
      this.esS.list().subscribe((data) => {
        this.esS.setList(data);
      });
    });
  }
}