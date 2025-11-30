import { Component } from '@angular/core';
import { EventoPeligroso } from '../../../models/evento-peligroso';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { EventoPeligrosoService } from '../../../services/evento-peligroso-service';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MatTooltipModule } from '@angular/material/tooltip';

@Component({
  selector: 'app-evento-peligroso-list',
  imports: [CommonModule, RouterLink,
    MatTableModule, MatIconModule, MatButtonModule, MatTooltipModule],
  templateUrl: './evento-peligroso-list.html',
  styleUrl: './evento-peligroso-list.css',
})
export class EventoPeligrosoList {
dataSource: MatTableDataSource<EventoPeligroso> = new MatTableDataSource();
displayedColumns: string[] = [
    'idEvento', 
    'descripcion', 
    'ubicacion', 
    'fechaHora', 
    'tipoEvento', 
    'nivelRiesgo',
    'estado',
    'usuario',      
    'notificacion', 
    'editar',
    'eliminar'
  ];
  constructor(private eV: EventoPeligrosoService){}

  ngOnInit(): void {
      this.eV.list().subscribe((data)=>{
        this.dataSource = new MatTableDataSource(data);
      });

    this.eV.getList().subscribe((data)=>{
      this.dataSource = new MatTableDataSource(data);
    });
  }

  eliminar(id:number){
    this.eV.delete(id).subscribe(data=>{
      this.eV.list().subscribe(data=>{
        this.eV.setList(data)
      })
    })
  }
}

