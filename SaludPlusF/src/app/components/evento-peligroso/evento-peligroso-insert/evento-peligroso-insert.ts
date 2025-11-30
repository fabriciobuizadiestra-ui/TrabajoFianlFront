import { Component, OnInit } from '@angular/core';
import { FormBuilder, FormControl, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { EventoPeligroso } from '../../../models/evento-peligroso';
import { EventoPeligrosoService } from '../../../services/evento-peligroso-service';
import { ActivatedRoute, Params, Router, RouterLink } from '@angular/router';
import { MatSelectModule } from '@angular/material/select';
import { MatIconModule } from '@angular/material/icon';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatInputModule } from '@angular/material/input';
import { CommonModule } from '@angular/common';
import { MatDatepicker, MatDatepickerModule } from '@angular/material/datepicker';
import { provideNativeDateAdapter } from '@angular/material/core';

@Component({
  selector: 'app-evento-peligroso-insert',
  imports: [CommonModule,
    ReactiveFormsModule,
    MatInputModule,
    MatButtonModule,
    MatCardModule,
    MatIconModule,
    RouterLink,
    MatSelectModule,
    MatDatepickerModule],
  providers: [provideNativeDateAdapter()],
  templateUrl: './evento-peligroso-insert.html',
  styleUrl: './evento-peligroso-insert.css',
})
export class EventoPeligrosoInsert implements OnInit{
form: FormGroup = new FormGroup({});
  eve: EventoPeligroso = new EventoPeligroso();
  edicion: boolean = false;
  id: number = 0;
  today = new Date();
  constructor(
    private eV: EventoPeligrosoService,
    private router: Router,
    private formBuilder: FormBuilder,
    private route: ActivatedRoute,

  ){}

  ngOnInit(): void {
      this.route.params.subscribe((data: Params)=>{
        this.id = data['id'];
        this.edicion = data['id'] != null;
      });

      this.form = this.formBuilder.group({
        id:[''],
        tip:['',Validators.required],
        descri:['',Validators.required],
        fech:['',Validators.required],
        ubi:['',Validators.required],
        lat:['',Validators.required],
        long:['',Validators.required],
        sever:['',Validators.required],
        esta:['',Validators.required],

      })
  }
  aceptar(): void {
    if(this.form.valid){
      this.eve.idEvento = this.form.value.id;
      this.eve.tipo = this.form.value.tip;
      this.eve.descripcion = this.form.value.descri;
      this.eve.fecha = this.form.value.fech;
      this.eve.ubicacion = this.form.value.ubi;
      this.eve.latitud = this.form.value.lat;
      this.eve.longitud = this.form.value.long;
      this.eve.severidad = this.form.value.sever;
      this.eve.estado = this.form.value.esta;
      if(this.edicion){
        this.eV.update(this.eve).subscribe(()=>{
          this.eV.list().subscribe((data) => {
            this.eV.setList(data);
        });
      });
    } else{
      this.eV.insert(this.eve).subscribe((data) => {
          this.eV.list().subscribe((data) => {
            this.eV.setList(data);
          });
        });
      }
      this.router.navigate(['eventos-peligrosos']);
    }
  }
init(){
    if(this.edicion){
      this.eV.listId(this.id).subscribe((data)=>{
        this.form = new FormGroup({
          id: new FormControl(data.idEvento),
          tip: new FormControl(data.tipo),
          descri: new FormControl(data.descripcion),
          fech: new FormControl (data.fecha),
          ubi: new FormControl (data.ubicacion),
          lat: new FormControl (data.latitud),
          long: new FormControl (data.longitud),
          sever: new FormControl(data.severidad),
          esta: new FormControl (data.estado)
        });
      });
    }
  }
}
