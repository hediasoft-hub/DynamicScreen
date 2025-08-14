import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class DatabaseService {

  private apiUrl = '/api/db';

  constructor(private http: HttpClient) { }

  connect(connectionDetails: any): Observable<any> {
    return this.http.post(`${this.apiUrl}/connect`, connectionDetails);
  }

  disconnect(): Observable<any> {
    return this.http.post(`${this.apiUrl}/disconnect`, {});
  }

  getTables(): Observable<string[]> {
    return this.http.get<string[]>(`${this.apiUrl}/tables`);
  }

  getColumns(tableName: string): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/tables/${tableName}/columns`);
  }

  getData(tableName: string): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/tables/${tableName}/data`);
  }

  insertData(tableName: string, data: any): Observable<any> {
    return this.http.post(`${this.apiUrl}/tables/${tableName}/data`, data);
  }

  updateData(tableName: string, data: any, pkColumn: string): Observable<any> {
    const params = new HttpParams().set('pkColumn', pkColumn);
    return this.http.put(`${this.apiUrl}/tables/${tableName}/data`, data, { params });
  }

  deleteData(tableName: string, pkData: any): Observable<any> {
    // The DELETE method with a body is not standard but supported by HttpClient.
    // The backend must be configured to handle it.
    return this.http.request('delete', `${this.apiUrl}/tables/${tableName}/data`, { body: pkData });
  }
}
