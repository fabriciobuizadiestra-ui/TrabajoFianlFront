import { Injectable } from '@angular/core';
import { environment } from '../../environments/environment';
import { HttpClient } from '@angular/common/http';
import { CitaPresencial } from '../models/cita-presencial';
import { Subject } from 'rxjs';
const base_url=environment.base
@Injectable({
  providedIn: 'root',
})
export class CitaPresencialService {
  private url = `${base_url}/CitaPresencial`;
  
  private listaCambio = new Subject<CitaPresencial[]>();
  constructor(private http: HttpClient) { }  
   list() {
    return this.http.get<CitaPresencial[]>(this.url);
  }
  insert(c: CitaPresencial) {
    return this.http.post(this.url, c, { responseType: 'text' });
  }

  setList(listaNueva: CitaPresencial[]) {
    this.listaCambio.next(listaNueva);
  }
  getList() {
    return this.listaCambio.asObservable();
  }
  listId(id: number) {
    return this.http.get<CitaPresencial>(`${this.url}/${id}`);
  }
  update(c: CitaPresencial) {
    return this.http.put(`${this.url}`, c, { responseType: 'text' });
  }
  delete(id: number) {
    return this.http.delete(`${this.url}/${id}`, { responseType: 'text' });
  }
  searchByConsultorio(consultorio: string) {
    const params = { consultorio: consultorio }; 
    return this.http.get<CitaPresencial[]>(`${this.url}/buscarPorConsultorio`, { params });
  }
}
