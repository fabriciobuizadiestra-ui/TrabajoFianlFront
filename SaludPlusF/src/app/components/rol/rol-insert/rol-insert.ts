import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { ActivatedRoute, Params, Router, RouterModule } from '@angular/router';
import { MatInputModule } from '@angular/material/input';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatSelectModule } from '@angular/material/select';
import { CommonModule } from '@angular/common';
import { MatRadioModule } from '@angular/material/radio';
import { MatNativeDateModule } from '@angular/material/core';
import { MatButtonModule } from '@angular/material/button';
import { Rol } from '../../../models/rol';
import { RolService } from '../../../services/rol-service';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatIconModule } from '@angular/material/icon';


@Component({
  selector: 'app-rol-insert',
  imports: [
    ReactiveFormsModule,
    MatInputModule,
    MatDatepickerModule,
    MatSelectModule,
    CommonModule,
    MatRadioModule,
    MatNativeDateModule,
    MatButtonModule,
    RouterModule,
    MatCardModule,
    MatFormFieldModule,
    MatIconModule,
  ],
  templateUrl: './rol-insert.html',
  styleUrl: './rol-insert.css',
})
export class RolInsert implements OnInit {
  form: FormGroup = new FormGroup({});  
  sof: Rol = new Rol();  
  edicion: boolean = false;

  id: number = 0;
  today = new Date();
  tipos: { value: string; viewValue: string }[] = [
  
    { value: 'SO', viewValue: 'SO' },  
    { value: 'Ofimática', viewValue: 'Ofimática' },  
  ];
  constructor(
     private sS: RolService,  
    private router: Router, 
    private formBuilder: FormBuilder, 
    private route: ActivatedRoute
  ) {}  

  ngOnInit(): void {   
  
    this.route.params.subscribe((data: Params) => {
      this.id = data['id'];
      this.edicion = data['id'] != null;
      this.init();
    });

    this.form = this.formBuilder.group({    
      id: [''],
      rol: ['', Validators.required], 
      idUsuario: ['', Validators.required],  
      
    });  
  }
  aceptar(): void {
 
    if (this.form.valid) {
      
      this.sof.idRol = this.form.value.id;
      this.sof.rol = this.form.value.rol;  
      this.sof.idUsuario = this.form.value.idUsuario;   

      if (this.edicion) {
        this.sS.update(this.sof).subscribe(() => {
          this.sS.list().subscribe((data) => {
            this.sS.setList(data);
          });
        });
      } else {
        this.sS.insert(this.sof).subscribe((data) => { 
          this.sS.list().subscribe((data) => { 
            this.sS.setList(data); 
          }); 
        }); 
      } 
      this.router.navigate(['roles']);  
    }  
  }
init() {
    this.sS.listId(this.id).subscribe((data) => {
      this.form.patchValue({
        idRol: data.idRol,
        rol: data.rol,
        idUsuario: data.idUsuario
      });
    });
  }
   
}

