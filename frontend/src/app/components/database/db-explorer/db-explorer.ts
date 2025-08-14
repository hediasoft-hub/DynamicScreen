import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatListModule } from '@angular/material/list';
import { MatCardModule } from '@angular/material/card';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { Observable } from 'rxjs';
import { DatabaseService } from '../../../services/database';
import { DataTableComponent } from '../data-table/data-table';

@Component({
  selector: 'app-db-explorer',
  standalone: true,
  imports: [
    CommonModule,
    MatListModule,
    MatCardModule,
    MatProgressSpinnerModule,
    DataTableComponent
  ],
  templateUrl: './db-explorer.html',
  styleUrl: './db-explorer.css'
})
export class DbExplorerComponent implements OnInit {
  tables$!: Observable<string[]>;
  columns$!: Observable<any[]>;
  selectedTable: string | null = null;

  constructor(private databaseService: DatabaseService) { }

  ngOnInit(): void {
    this.tables$ = this.databaseService.getTables();
  }

  onTableSelect(tableName: string): void {
    this.selectedTable = tableName;
    this.columns$ = this.databaseService.getColumns(tableName);
  }
}
