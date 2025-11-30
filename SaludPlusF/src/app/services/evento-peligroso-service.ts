import { Injectable } from '@angular/core';
import { environment } from '../../environments/environment';
import { EventoPeligroso } from '../models/evento-peligroso';
import { HttpClient } from '@angular/common/http';
import { Subject } from 'rxjs';

const base_url = environment.base;

@Injectable({
  providedIn: 'root',
})
export class EventoPeligrosoService {
  private url = `${base_url}/eventos-peligrosos`;
    private listaCambio = new Subject<EventoPeligroso[]>();
  
    constructor(private http:HttpClient){}
      list() {
      return this.http.get<EventoPeligroso[]>(this.url);
    }
    insert(ep: EventoPeligroso) {
      return this.http.post(this.url, ep);
    }
  
    setList(listaNueva: EventoPeligroso[]) {
      this.listaCambio.next(listaNueva);
    }
  
    getList() {
      return this.listaCambio.asObservable();
    }
    listId(id: number) {
      return this.http.get<EventoPeligroso>(`${this.url}/${id}`);
    }
    update(ep: EventoPeligroso) {
      return this.http.put(`${this.url}`, ep, { responseType: 'text' });
    }
    delete(id: number) {
      return this.http.delete(`${this.url}/${id}`, { responseType: 'text' });
    }
}
