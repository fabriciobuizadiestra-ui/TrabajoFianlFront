import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Params, Router, RouterLink } from '@angular/router';
import { CommonModule } from '@angular/common';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatIconModule } from '@angular/material/icon';

import { Medicamentos } from '../../../models/medicamentos';
import { MedicamentosService } from '../../../services/medicamentos-service';
import { MatSelectModule } from '@angular/material/select';
import { CitaMedica } from '../../../models/cita-medica';
import { CitaMedicaService } from '../../../services/cita-medica-service.ts';

@Component({
  selector: 'app-medicamentos-insert',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatInputModule,
    MatButtonModule,
    MatCardModule,
    MatIconModule,
    RouterLink,
    MatSelectModule
  ],
  templateUrl: './medicamentos-insert.html',
  styleUrl: './medicamentos-insert.css',
})
export class MedicamentosInsert implements OnInit {
  
  form: FormGroup = new FormGroup({});
  med: Medicamentos = new Medicamentos();
  edicion: boolean = false;
  id: number = 0;

  listaCitas: CitaMedica[] = [];

  constructor(
    private Ms: MedicamentosService,
    private CitaService: CitaMedicaService,
    private router: Router,
    private formBuilder: FormBuilder,
    private route: ActivatedRoute,
  ) {}

  ngOnInit(): void {
    this.CitaService.list().subscribe(data => {
      this.listaCitas = data;
    });

    this.route.params.subscribe((data: Params) => {
      this.id = data['id'];
      this.edicion = data['id'] != null;
      if (this.edicion) {
        this.init();
      }
    });

    this.form = this.formBuilder.group({
      id: [''],
      nomb: ['', Validators.required],
      dosi: ['', Validators.required],
      frec: ['', Validators.required],
      dura: ['', Validators.required],
      idCita: ['', Validators.required] 
    });
  }

  aceptar(): void {
    if (this.form.valid) {
      this.med.idMedicamento = this.form.value.id;
      this.med.nombre = this.form.value.nomb;
      this.med.dosis = this.form.value.dosi;
      this.med.frecuencia = this.form.value.frec;
      this.med.duracion = this.form.value.dura;
      
      this.med.idCita = this.form.value.idCita;

      if (this.edicion) {
        this.Ms.update(this.med).subscribe(() => {
          this.Ms.list().subscribe(data => this.Ms.setList(data));
          this.router.navigate(['/Medicamentos']);
        });
      } else {
        this.Ms.insert(this.med).subscribe(() => {
          this.Ms.list().subscribe(data => this.Ms.setList(data));
          this.router.navigate(['/Medicamentos']);
        });
      }
    }
  }

  init() {
    if (this.edicion) {
      this.Ms.listId(this.id).subscribe((data) => {
        this.form.patchValue({
          id: data.idMedicamento,
          nomb: data.nombre,
          dosi: data.dosis,
          frec: data.frecuencia,
          dura: data.duracion,
          idCita: data.idCita 
        });
      });
    }
  }
}