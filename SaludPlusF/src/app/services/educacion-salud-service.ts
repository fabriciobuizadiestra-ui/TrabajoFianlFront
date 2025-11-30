import { Injectable } from '@angular/core';
import { EducacionSalud } from '../models/educacion-salud';
import { environment } from '../../environments/environment';
import { Subject } from 'rxjs';
import { HttpClient } from '@angular/common/http';

const base_url = environment.base;

@Injectable({
  providedIn: 'root',
})
export class EducacionSaludService {
  private url = `${base_url}/educacion-salud`; 
  private listaCambio = new Subject<EducacionSalud[]>();

  constructor(private http: HttpClient) { }

  list() {
    return this.http.get<EducacionSalud[]>(this.url);
  }

  insert(es: EducacionSalud) {
    return this.http.post(this.url, es);
  }

  setList(listaNueva: EducacionSalud[]) {
    this.listaCambio.next(listaNueva);
  }

  getList() {
    return this.listaCambio.asObservable();
  }

  update(es: EducacionSalud) {
    return this.http.put(this.url, es);
  }

  delete(id: number) {
    return this.http.delete(`${this.url}/${id}`);
  }

  listId(id: number) {
    return this.http.get<EducacionSalud>(`${this.url}/${id}`);
  }
}
