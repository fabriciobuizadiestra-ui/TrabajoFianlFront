import { Injectable } from '@angular/core';
import { environment } from '../../environments/environment';
import { Subject, Observable } from 'rxjs';
import { HttpClient } from '@angular/common/http';
import { Notificaciones } from '../models/notificaciones';

const base_url = environment.base;

@Injectable({
  providedIn: 'root'
})
export class NotificacionesServices {
  private url = `${base_url}/notificaciones`; // Endpoint de tu controller
  private listaCambio = new Subject<Notificaciones[]>();

  constructor(private http: HttpClient) { } 

  list(): Observable<Notificaciones[]> {
    return this.http.get<Notificaciones[]>(this.url);
  }

  insert(u: Notificaciones) {
    // Devuelve String, como tu controller
    return this.http.post(this.url, u, { responseType: 'text' });
  }

  setList(listaNueva: Notificaciones[]) {
    this.listaCambio.next(listaNueva);
  }

  getList() {
    return this.listaCambio.asObservable();
  }
  
  // Aunque no está en tu controller, lo incluyo porque
  // tu plantilla lo tiene y el ...-insert lo necesitará.
  listId(id: number) {
    return this.http.get<Notificaciones>(`${this.url}/${id}`);
  }
 
  // Lo mismo para update
  update(u: Notificaciones) {
    return this.http.put(`${this.url}`, u, { responseType: 'text' });
  }

  // Lo mismo para delete
  delete(id: number) {
    return this.http.delete(`${this.url}/${id}`, { responseType: 'text' });
  }
}