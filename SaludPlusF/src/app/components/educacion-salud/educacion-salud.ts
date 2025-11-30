import { Component } from '@angular/core';
import { ActivatedRoute, RouterOutlet } from '@angular/router';
import { EducacionSaludList } from './educacion-salud-list/educacion-salud-list';

@Component({
  selector: 'app-educacion-salud',
  imports: [RouterOutlet,EducacionSaludList],
  templateUrl: './educacion-salud.html',
  styleUrl: './educacion-salud.css',
})
export class EducacionSalud {
  constructor(public route:ActivatedRoute){}
}
