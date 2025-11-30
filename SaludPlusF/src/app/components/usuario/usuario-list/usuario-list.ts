import { Component, OnInit } from '@angular/core';
import { Usuario } from '../../../models/Usuario';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { UsuarioServiceTs } from '../../../services/usuario-service.ts';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MatTooltipModule } from '@angular/material/tooltip';

@Component({
  selector: 'app-usuario-list',
  imports: [CommonModule, RouterLink,
      MatTableModule, MatIconModule, MatButtonModule, MatTooltipModule],
  templateUrl: './usuario-list.html',
  styleUrl: './usuario-list.css',
})
export class UsuarioList implements OnInit{
dataSource:MatTableDataSource<Usuario> = new MatTableDataSource();
  displayedColumns: string[] = [
    'idUsuario',
    'nombre',
    'dni',
    'editar',
    'eliminar'
  ];

  constructor(private Us: UsuarioServiceTs){}

  ngOnInit(): void {
    this.Us.list().subscribe((data) => {
      this.dataSource = new MatTableDataSource(data);
    });

    this.Us.getList().subscribe((data) => {
      this.dataSource = new MatTableDataSource(data);
    });
  }

  eliminar(id: number) {
    this.Us.delete(id).subscribe(() => {
      this.Us.list().subscribe((data) => {
        this.Us.setList(data);
      });
    });
  }
}
