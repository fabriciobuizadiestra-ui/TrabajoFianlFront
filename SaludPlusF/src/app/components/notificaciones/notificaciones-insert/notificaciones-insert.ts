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
import { Notificaciones } from '../../../models/notificaciones';
import { NotificacionesServices } from '../../../services/notificaciones-services';
import { MatRadioModule } from '@angular/material/radio';


@Component({
  selector: 'app-notificaciones-insert',
  standalone: true,
  imports: [
    CommonModule, ReactiveFormsModule, RouterLink,
    MatInputModule, MatButtonModule, MatSelectModule,
    MatDatepickerModule, MatNativeDateModule, MatCardModule,
    MatIconModule, MatFormFieldModule, MatRadioModule,
  ],
  templateUrl: './notificaciones-insert.html',
  styleUrl: './notificaciones-insert.css'
})
export class NotificacionesInsert implements OnInit {

  form: FormGroup = new FormGroup({});
  cita: Notificaciones = new Notificaciones();
  edicion: boolean = false;
  id: number = 0;
  today = new Date();

  constructor(
    private cms: NotificacionesServices,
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
        idNotificaciones: data.idNotificacion,
        titulo: data.titulo,
        mensaje: data.mensaje,
        fechaEnvio: data.fechaEnvio,
        leido: data.leido,
        idUsuario: data.idUsuario
      });
    });
  }
}