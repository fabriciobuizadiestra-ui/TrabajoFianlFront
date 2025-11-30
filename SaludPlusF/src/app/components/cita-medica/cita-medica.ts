import { Component } from '@angular/core';
import { ActivatedRoute, RouterOutlet } from '@angular/router';
import { CitaMedicaList } from './cita-medica-list/cita-medica-list';

@Component({
  selector: 'app-cita-medica',
  imports: [RouterOutlet,CitaMedicaList],
  templateUrl: './cita-medica.html',
  styleUrl: './cita-medica.css',
})
export class CitaMedica {
  constructor(public route:ActivatedRoute){}

}
