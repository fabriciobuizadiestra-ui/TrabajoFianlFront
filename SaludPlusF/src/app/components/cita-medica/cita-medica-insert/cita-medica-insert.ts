import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Params, Router, RouterLink } from '@angular/router';
import { CommonModule } from '@angular/common';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatSelectModule } from '@angular/material/select';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatNativeDateModule } from '@angular/material/core';
import { MatCardModule } from '@angular/material/card';
import { MatIconModule } from '@angular/material/icon';
import { MatFormFieldModule } from '@angular/material/form-field';
import { CitaMedica } from '../../../models/cita-medica';
import { CitaMedicaService } from '../../../services/cita-medica-service.ts';

@Component({
  selector: 'app-cita-medica-insert',
  standalone: true,
  imports: [
    CommonModule, ReactiveFormsModule, RouterLink,
    MatInputModule, MatButtonModule, MatSelectModule,
    MatDatepickerModule, MatNativeDateModule, MatCardModule,
    MatIconModule, MatFormFieldModule
  ],
  templateUrl: './cita-medica-insert.html',
  styleUrl: './cita-medica-insert.css'
})
export class CitaMedicaInsert implements OnInit {

  form: FormGroup = new FormGroup({});
  cita: CitaMedica = new CitaMedica();
  edicion: boolean = false;
  id: number = 0;
  today = new Date();

  constructor(
    private cms: CitaMedicaService,
    private router: Router,
    private fb: FormBuilder,
    private route: ActivatedRoute
  ) {}

  ngOnInit(): void {
    this.route.params.subscribe((data: Params) => {
      this.id = data['id'];
      this.edicion = data['id'] != null;
      if (this.edicion) {
        this.init();
      }
    });

    this.form = this.fb.group({
      idCita: [{ value: 0, disabled: true }],
      fecha: [new Date(), Validators.required],
      hora: ['', Validators.required],
      tipo: ['Presencial', Validators.required],
      estado: ['Pendiente', Validators.required],
      motivo: ['', Validators.required],
      duracionMin: [30, [Validators.required, Validators.min(1)]],
      idUsuario: ['', [Validators.required, Validators.pattern("^[0-9]*$")]] 
    });
  }

  aceptar(): void {
    if (this.form.valid) {
      this.cita = this.form.getRawValue();

      if (this.edicion) {
        this.cms.update(this.cita).subscribe(() => {
          this.cms.list().subscribe(data => this.cms.setList(data));
          this.router.navigate(['/citas']);
        });
      } else {
        this.cms.insert(this.cita).subscribe(() => {
          this.cms.list().subscribe(data => this.cms.setList(data));
          this.router.navigate(['/citas']);
        });
      }
    }
  }

  init() {
    this.cms.listId(this.id).subscribe((data) => {
      this.form.patchValue({
        idCita: data.idCita,
        fecha: data.fecha,
        hora: data.hora,
        tipo: data.tipo,
        estado: data.estado,
        motivo: data.motivo,
        duracionMin: data.duracionMin,
        idUsuario: data.idUsuario
      });
    });
  }
}