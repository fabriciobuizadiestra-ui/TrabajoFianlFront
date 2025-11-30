import { Injectable } from '@angular/core';
import { environment } from '../../environments/environment';
import { Subject, Observable } from 'rxjs';
import { HttpClient } from '@angular/common/http';
import { Rol } from '../models/rol';

const base_url = environment.base;

@Injectable({
  providedIn: 'root'
})
export class RolService {
  private url = `${base_url}/roles`; // Endpoint de tu controller
  private listaCambio = new Subject<Rol[]>();

  constructor(private http: HttpClient) { } 

  list(): Observable<Rol[]> {
    return this.http.get<Rol[]>(this.url);
  }

  insert(u: Rol) {
    // Devuelve String, como tu controller
    return this.http.post(this.url, u, { responseType: 'text' });
  }

  setList(listaNueva: Rol[]) {
    this.listaCambio.next(listaNueva);
  }

  getList() {
    return this.listaCambio.asObservable();
  }
  
  // Aunque no está en tu controller, lo incluyo porque
  // tu plantilla lo tiene y el ...-insert lo necesitará.
  listId(id: number) {
    return this.http.get<Rol>(`${this.url}/${id}`);
  }
 
  // Lo mismo para update
  update(u: Rol) {
    return this.http.put(`${this.url}`, u, { responseType: 'text' });
  }

  // Lo mismo para delete
  delete(id: number) {
    return this.http.delete(`${this.url}/${id}`, { responseType: 'text' });
  }
}