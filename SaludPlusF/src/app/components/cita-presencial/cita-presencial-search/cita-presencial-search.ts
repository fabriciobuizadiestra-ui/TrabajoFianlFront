import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { MatInputModule } from '@angular/material/input';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MatTooltipModule } from '@angular/material/tooltip';
import { CitaPresencial } from '../../../models/cita-presencial';
import { CitaPresencialService } from '../../../services/cita-presencial-service';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-cita-presencial-search',
  standalone: true,
  imports: [
    ReactiveFormsModule, CommonModule,
    MatTableModule, MatInputModule, MatIconModule,
    MatButtonModule, MatTooltipModule
],
  templateUrl: './cita-presencial-search.html',
  styleUrl: './cita-presencial-search.css'
})
export class CitaPresencialSearch implements OnInit {

  dataSource: MatTableDataSource<CitaPresencial> = new MatTableDataSource();
  displayedColumns: string[] = ['idCita', 
    'direccion', 
    'consultorio', 
    'piso', 
    'latitud', 
    'longitud', 
    'ambulancia'];
  busqueda:string= "";
  mensaje:string= "";
  form: FormGroup;
  Results: boolean = false;

  constructor(private cs: CitaPresencialService, private fb: FormBuilder) {
    this.form = this.fb.group({
      busqueda: [''],
    });
  }

  ngOnInit(): void {
    this.cs.list().subscribe((data) => {
      this.dataSource = new MatTableDataSource(data);
    });
      this.form.get('busqueda')?.valueChanges.subscribe((value)=>{
      this.busqueda=value;
      this.buscar();
    });
  }

  buscar(){
    const termino =this.busqueda.trim();
    if(termino==''){
      this.cs.list().subscribe((data) =>{
        this.dataSource = new MatTableDataSource(data);
      });
      return;
    }
    this.cs.searchByConsultorio(termino).subscribe((data)=>{
      this.dataSource = new MatTableDataSource(data);
      this.Results = data.length === 0;
    },
    (err) =>{
      if(err.status ===404){
        this.dataSource = new MatTableDataSource(); 
        this.Results = true;
      }
      else {
        console.error('Error inesperado:', err);
      }
    }
  );
  }
}