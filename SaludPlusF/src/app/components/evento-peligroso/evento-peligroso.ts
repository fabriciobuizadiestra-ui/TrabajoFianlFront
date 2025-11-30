import { Component } from '@angular/core';
import { ActivatedRoute, RouterOutlet } from '@angular/router';
import { EventoPeligrosoService } from '../../services/evento-peligroso-service';
import { EventoPeligrosoList } from './evento-peligroso-list/evento-peligroso-list';

@Component({
  selector: 'app-evento-peligroso',
  imports: [RouterOutlet,EventoPeligrosoList],
  templateUrl: './evento-peligroso.html',
  styleUrl: './evento-peligroso.css',
})
export class EventoPeligroso {
  constructor(public route:ActivatedRoute){}

}
