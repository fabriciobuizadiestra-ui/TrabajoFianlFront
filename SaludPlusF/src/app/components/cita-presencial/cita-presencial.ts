import { Component } from '@angular/core';
import { ActivatedRoute, RouterOutlet } from '@angular/router';
import { CitaPresencialList } from './cita-presencial-list/cita-presencial-list';

@Component({
  selector: 'app-cita-presencial',
  imports: [RouterOutlet,CitaPresencialList],
  templateUrl: './cita-presencial.html',
  styleUrl: './cita-presencial.css',
})
export class CitaPresencial {
  constructor(public route:ActivatedRoute){}
}
