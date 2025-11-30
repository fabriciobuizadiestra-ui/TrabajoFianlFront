import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { debounceTime } from 'rxjs/operators';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { MatInputModule } from '@angular/material/input';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MatTooltipModule } from '@angular/material/tooltip';
import { Medicamentos } from '../../../models/medicamentos';
import { MedicamentosService } from '../../../services/medicamentos-service';

@Component({
  selector: 'app-medicamentos-search',
  standalone: true,
  imports: [
    CommonModule, ReactiveFormsModule, RouterLink,
    MatTableModule, MatInputModule, MatIconModule, 
    MatButtonModule, MatTooltipModule
  ],
  templateUrl: './medicamentos-search.html',
  styleUrl: './medicamentos-search.css',
})
export class MedicamentosSearch implements OnInit {
  
  dataSource: MatTableDataSource<Medicamentos> = new MatTableDataSource();
  displayedColumns: string[] = ['idMedicamento', 'nombre', 'dosis', 'frecuencia', 'duracion', 'idCita', 'editar'];
  
  form: FormGroup;
  Results: boolean = false;

  constructor(private Ms: MedicamentosService, private fb: FormBuilder) {
    this.form = this.fb.group({
      busqueda: [''],
    });
  }

  ngOnInit(): void {
    // Carga inicial
    this.Ms.list().subscribe((data) => {
      this.dataSource = new MatTableDataSource(data);
    });

    this.form.get('busqueda')?.valueChanges.pipe(
      debounceTime(500)
    ).subscribe((value) => {
      this.buscar(value);
    });
  }

  buscar(termino: string) {
    termino = termino ? termino.trim() : '';

    if (termino === '') {
      this.Ms.list().subscribe((data) => {
        this.dataSource = new MatTableDataSource(data);
        this.Results = false;
      });
      return;
    }

    this.Ms.searchName(termino).subscribe(
      (data) => {
        this.dataSource = new MatTableDataSource(data);
        this.Results = data.length === 0;
      },
      (err) => {
        if (err.status === 404) {
          this.dataSource = new MatTableDataSource();
          this.Results = true;
        }
      }
    );
  }
}