import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Params, Router, RouterLink } from '@angular/router';
import { CommonModule } from '@angular/common';

// Material Imports
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatIconModule } from '@angular/material/icon';
import { MatSelectModule } from '@angular/material/select';
import { MatDatepickerModule } from '@angular/material/datepicker'; // <-- FALTABA
import { MatFormFieldModule } from '@angular/material/form-field'; // <-- FALTABA
import { provideNativeDateAdapter } from '@angular/material/core'; // <-- FALTABA

import { EducacionSalud } from '../../../models/educacion-salud';
import { EducacionSaludService } from '../../../services/educacion-salud-service';

@Component({
  selector: 'app-educacion-salud-insert',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatInputModule,
    MatButtonModule,
    MatCardModule,
    MatIconModule,
    RouterLink,
    MatSelectModule,
    MatDatepickerModule, // <-- AÑADIDO
    MatFormFieldModule   // <-- AÑADIDO
  ],
  providers: [provideNativeDateAdapter()], // <-- IMPORTANTE PARA EL CALENDARIO
  templateUrl: './educacion-salud-insert.html',
  styleUrl: './educacion-salud-insert.css',
})
export class EducacionSaludInsert implements OnInit {
  
  form: FormGroup = new FormGroup({});
  edu: EducacionSalud = new EducacionSalud();
  edicion: boolean = false;
  id: number = 0;
  today: Date = new Date();

  tipos: any[] = [
    { value: 'Articulo', viewValue: 'Artículo' },
    { value: 'Noticia', viewValue: 'Noticia' },
    { value: 'Guia', viewValue: 'Guía' }
  ];

  constructor(
    private esS: EducacionSaludService,
    private router: Router,
    private formBuilder: FormBuilder, 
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

    this.form = this.formBuilder.group({
      id: [''],
      ti: ['', Validators.required],
      titu: ['', Validators.required],
      descri: ['', Validators.required],
      fechaPu: [new Date(), Validators.required],
      idOrga: ['', [Validators.required, Validators.pattern("^[0-9]*$")]], // Validación numérica
    });
  }

  aceptar(): void {
    if (this.form.valid) {
      // Copiamos los valores del formulario
      const datos = this.form.value;

      this.edu.idEdu = datos.id; // Asegúrate que tu modelo sea idEdu o idEducacion
      this.edu.tipo = datos.ti;
      this.edu.titulo = datos.titu;
      this.edu.descripcion = datos.descri;
      this.edu.idOrganizacion = datos.idOrga;

      // CORRECCIÓN DE FECHA: Objeto Date -> String "YYYY-MM-DD"
      if (datos.fechaPu) {
        const fechaOriginal = new Date(datos.fechaPu);
        fechaOriginal.setMinutes(fechaOriginal.getMinutes() - fechaOriginal.getTimezoneOffset());
        this.edu.fechaPublicacion = fechaOriginal.toISOString().split('T')[0];
      }

      if (this.edicion) {
        this.esS.update(this.edu).subscribe(() => {
          this.esS.list().subscribe(d => this.esS.setList(d));
          this.router.navigate(['/EducacionSalud']);
        });
      } else {
        this.esS.insert(this.edu).subscribe(() => {
          this.esS.list().subscribe(d => this.esS.setList(d));
          this.router.navigate(['/EducacionSalud']);
        });
      }
    }
  }

  init() {
    this.esS.listId(this.id).subscribe((data) => {
      this.form.patchValue({
        id: data.idEdu,
        ti: data.tipo,
        titu: data.titulo,
        descri: data.descripcion,
        fechaPu: new Date(data.fechaPublicacion.replace(/-/g, '/')),
        idOrga: data.idOrganizacion,
      });
    });
  }
}