import { Injectable } from '@angular/core';
import { environment } from '../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { Medicamentos } from '../models/medicamentos';
import { Subject } from 'rxjs';

const base_url = environment.base;

@Injectable({
  providedIn: 'root',
})
export class MedicamentosService {
  private url = `${base_url}/medicamentos`;
  private listaCambio = new Subject<Medicamentos[]>();

  constructor(private http:HttpClient){}
    list() {
    return this.http.get<Medicamentos[]>(this.url);
  }
  insert(m: Medicamentos) {
    return this.http.post(this.url, m);
  }

  setList(listaNueva: Medicamentos[]) {
    this.listaCambio.next(listaNueva);
  }

  getList() {
    return this.listaCambio.asObservable();
  }
  listId(id: number) {
    return this.http.get<Medicamentos>(`${this.url}/${id}`);
  }
  update(m: Medicamentos) {
    return this.http.put(`${this.url}`, m, { responseType: 'text' });
  }
  delete(id: number) {
    return this.http.delete(`${this.url}/${id}`, { responseType: 'text' });
  }

  searchName(nombre: string) {
    const params = {nombre: nombre};
    return this.http.get<Medicamentos[]>(`${this.url}/busquedas`, { params });
  }
}
