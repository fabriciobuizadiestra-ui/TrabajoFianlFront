import { Component, OnInit } from '@angular/core';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { CommonModule } from '@angular/common';
import { RouterLink } from '@angular/router';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';
import { MatTooltipModule } from '@angular/material/tooltip';
import { Rol } from '../../../models/rol';
import { RolService } from '../../../services/rol-service';


@Component({
  selector: 'app-rol-list',
  imports: [CommonModule, RouterLink,
      MatTableModule, MatIconModule, MatButtonModule, MatTooltipModule],
  templateUrl: './rol-list.html',
  styleUrl: './rol-list.css',
})
export class RolList implements OnInit{
dataSource:MatTableDataSource<Rol> = new MatTableDataSource();
  displayedColumns: string[] = ['idRol', 'rol', 'idUsuario'];


  constructor(private Us: RolService){}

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
