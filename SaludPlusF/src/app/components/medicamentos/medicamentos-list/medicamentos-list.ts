import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MatTooltipModule } from '@angular/material/tooltip';
import { Medicamentos } from '../../../models/medicamentos';
import { MedicamentosService } from '../../../services/medicamentos-service';

@Component({
  selector: 'app-medicamentos-list',
  standalone: true,
  imports: [
    CommonModule, RouterLink,
    MatTableModule, MatIconModule, MatButtonModule, MatTooltipModule
  ],
  templateUrl: './medicamentos-list.html',
  styleUrl: './medicamentos-list.css',
})
export class MedicamentosList implements OnInit {
  
  dataSource: MatTableDataSource<Medicamentos> = new MatTableDataSource();
  displayedColumns: string[] = [
    'idMedicamento', 
    'nombre', 
    'dosis', 
    'frecuencia', 
    'duracion', 
    'idCita',
    'editar', 
    'eliminar'
  ];

  constructor(private Ms: MedicamentosService) {}

  ngOnInit(): void {
    this.Ms.list().subscribe((data) => {
      this.dataSource = new MatTableDataSource(data);
    });

    this.Ms.getList().subscribe((data) => {
      this.dataSource = new MatTableDataSource(data);
    });
  }

  eliminar(id: number) {
    this.Ms.delete(id).subscribe(() => {
      this.Ms.list().subscribe((data) => {
        this.Ms.setList(data);
      });
    });
  }
}