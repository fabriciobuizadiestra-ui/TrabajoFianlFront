import { Injectable } from '@angular/core';
import { Subject } from 'rxjs';
import { CitaMedica } from '../models/cita-medica';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../environments/environment';
const base_url=environment.base

@Injectable({
  providedIn: 'root',
})
export class CitaMedicaService {
  private url = `${base_url}/citas`; 
  private listaCambio = new Subject<CitaMedica[]>();

  constructor(private http: HttpClient) { }

  list() {
    return this.http.get<CitaMedica[]>(this.url);
  }

  insert(c: CitaMedica) {
    return this.http.post(this.url, c);
  }

  setList(listaNueva: CitaMedica[]) {
    this.listaCambio.next(listaNueva);
  }

  getList() {
    return this.listaCambio.asObservable();
  }

  update(c: CitaMedica) {
    return this.http.put(this.url, c);
  }

  delete(id: number) {
    return this.http.delete(`${this.url}/${id}`);
  }

  listId(id: number) {
    return this.http.get<CitaMedica>(`${this.url}/${id}`);
  }
}