import { Component } from '@angular/core';
import { ActivatedRoute,RouterOutlet } from '@angular/router';
import { MedicamentosList } from './medicamentos-list/medicamentos-list';

@Component({
  selector: 'app-medicamentos',
  imports: [RouterOutlet,MedicamentosList],
  templateUrl: './medicamentos.html',
  styleUrl: './medicamentos.css',
})
export class Medicamentos {
  constructor(public route:ActivatedRoute){}
}
