import { CommonModule } from "@angular/common";
import { Component, OnInit } from "@angular/core";
import { FormBuilder, FormControl, FormGroup, ReactiveFormsModule, Validators } from "@angular/forms";
import { MatButtonModule, MatIconButton } from "@angular/material/button";
import { MatNativeDateModule } from "@angular/material/core";
import { MatDatepickerModule } from "@angular/material/datepicker";
import { MatInputModule } from "@angular/material/input";
import { MatRadioModule } from "@angular/material/radio";
import { MatSelectModule } from "@angular/material/select";
import { CitaPresencialService } from "../../../services/cita-presencial-service";
import { ActivatedRoute, Params, Router, RouterLink } from "@angular/router";
import { CitaPresencial } from "../../../models/cita-presencial";
import { MatCardModule } from "@angular/material/card";
import { MatIconModule } from "@angular/material/icon";


@Component({
  selector: 'app-cita-presencial-insert',
  standalone: true,
  imports: [
    ReactiveFormsModule,
    MatInputModule,
    MatDatepickerModule,
    MatSelectModule,
    CommonModule,
    MatRadioModule,
    MatNativeDateModule,
    MatButtonModule,
    MatCardModule,
    MatIconModule,
    RouterLink,
  ],
  templateUrl: './cita-presencial-insert.html',
  styleUrl: './cita-presencial-insert.css'
})
export class CitaPresencialInsert implements OnInit {
  form: FormGroup = new FormGroup({}); 
  edicion: boolean = false;
  id: number = 0;
  cita: CitaPresencial = new CitaPresencial();

  constructor(
    private cs: CitaPresencialService,  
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
      direc:['',Validators.required], 
      consul:['',Validators.required],
      pi:['',Validators.required],
      lat:['',Validators.required],
      long:['',Validators.required],
      ambulancia:[false,Validators.required],
    });  
  }
  aceptar(): void{
    if(this.form.valid){
      this.cita.idCita = this.form.value.id;
      this.cita.direccion = this.form.value.direc;
      this.cita.consultorio = this.form.value.consul;
      this.cita.piso = this.form.value.pi;
      this.cita.latitud = this.form.value.lat;
      this.cita.longitud = this.form.value.long;
      this.cita.requiereAmbulancia = this.form.value.ambulancia;
      if(this.edicion){
        this.cs.update(this.cita).subscribe(() => {
          this.cs.list().subscribe((data) => {
            this.cs.setList(data);
          });
        });
      }else {
        this.cs.insert(this.cita).subscribe((data) => { 
          this.cs.list().subscribe((data) => { 
            this.cs.setList(data); 
          }); 
        }); 
      }  
      this.router.navigate(['citapresencial']);  
    }
  }
  init(){
    if(this.edicion){
      this.cs.listId(this.id).subscribe((data) =>{
        this.form = new FormGroup({
          id: new FormControl(data.idCita),
          direc:new FormControl(data.direccion), 
          consul:new FormControl(data.consultorio),
          pi:new FormControl(data.piso),
          lat:new FormControl(data.latitud),
          long:new FormControl(data.longitud),
          ambulancia:new FormControl(data.requiereAmbulancia),
        });
      });
    }
  }
}