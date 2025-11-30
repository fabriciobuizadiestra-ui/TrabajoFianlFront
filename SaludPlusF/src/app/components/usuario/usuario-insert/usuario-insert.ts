import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { MatButtonModule } from '@angular/material/button';
import { MatCardModule } from '@angular/material/card';
import { MatIconModule } from '@angular/material/icon';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { ActivatedRoute, Params, Router, RouterLink } from '@angular/router';
import { Usuario } from '../../../models/Usuario';
import { UsuarioServiceTs } from '../../../services/usuario-service.ts';
import { MatFormFieldModule } from '@angular/material/form-field';

@Component({
  selector: 'app-usuario-insert',
  standalone: true,
  imports: [CommonModule,
    ReactiveFormsModule,
    MatInputModule,
    MatButtonModule,
    MatCardModule,
    MatIconModule,
    RouterLink,
    MatSelectModule,
    MatFormFieldModule],
  templateUrl: './usuario-insert.html',
  styleUrl: './usuario-insert.css',
})
export class UsuarioInsert implements OnInit{
  form: FormGroup = new FormGroup({});
  usu:Usuario = new Usuario();
  edicion: boolean = false;
  id: number =0;

  constructor(
    private Us: UsuarioServiceTs,
    private router: Router, 
    private formBuilder: FormBuilder, 
    private route: ActivatedRoute
  ){}

  ngOnInit(): void{
    this.route.params.subscribe((data:Params)=>{
      this.id =data['id'];
      this.edicion =data['id'] != null;
      this.init();

    });

    this.form = this.formBuilder.group({
      id: [''],
      nomb: ['', Validators.required],
      carn: ['', Validators.required],
      corr: ['', Validators.required],
      telef:['', Validators.required],
      direc:['',Validators.required],
      comun:['',Validators.required],
    });
  }
  aceptar(): void {
    if(this.form.valid){
          this.usu.idUsuario = this.form.value.id;
          this.usu.nombre = this.form.value.nomb;
          this.usu.dni = this.form.value.carn;
          this.usu.correo = this.form.value.corr;
          this.usu.telefono = this.form.value.telef;
          this.usu.direccion = this.form.value.direc;
          this.usu.comunidad = this.form.value.comun;

          if (this.edicion){
            this.Us.update(this.usu).subscribe(() => {
              this.Us.list().subscribe((data)=>{
                this.Us.setList(data);
              });
            });
          } else {
            this.Us.insert(this.usu).subscribe((data)=>{
              this.Us.list().subscribe((data) =>{
                this.Us.setList(data);
              });
            });
          }
          this.router.navigate(['Usuario'])
    }
  }
init(){
      if(this.edicion){
        this.Us.listId(this.id).subscribe((data)=>{
          this.form = new FormGroup({
           id: new FormControl(data.idUsuario),
           nomb: new FormControl(data.nombre),
           carn: new FormControl(data.dni),
           corr: new FormControl(data.correo),
           telef: new FormControl(data.telefono),
           direc: new FormControl(data.direccion),
           comun: new FormControl(data.comunidad)
          });
        });
      }
    }
}
