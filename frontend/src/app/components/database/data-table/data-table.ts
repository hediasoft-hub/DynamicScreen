import { Component, Input, OnChanges, SimpleChanges, ViewChild } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatTableDataSource, MatTableModule } from '@angular/material/table';
import { MatPaginator, MatPaginatorModule } from '@angular/material/paginator';
import { MatSort, MatSortModule } from '@angular/material/sort';
import { MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { DatabaseService } from '../../../services/database';

@Component({
  selector: 'app-data-table',
  standalone: true,
  imports: [
    CommonModule,
    MatTableModule,
    MatPaginatorModule,
    MatSortModule,
    MatProgressSpinnerModule
  ],
  templateUrl: './data-table.html',
  styleUrl: './data-table.css'
})
export class DataTableComponent implements OnChanges {
  @Input() tableName!: string;

  displayedColumns: string[] = [];
  dataSource!: MatTableDataSource<any>;
  isLoading = false;

  @ViewChild(MatPaginator) paginator!: MatPaginator;
  @ViewChild(MatSort) sort!: MatSort;

  constructor(private databaseService: DatabaseService) { }

  ngOnChanges(changes: SimpleChanges): void {
    if (changes['tableName'] && this.tableName) {
      this.fetchData();
    }
  }

  fetchData(): void {
    this.isLoading = true;
    this.databaseService.getData(this.tableName).subscribe(data => {
      if (data && data.length > 0) {
        this.displayedColumns = Object.keys(data[0]);
        this.dataSource = new MatTableDataSource(data);
        this.dataSource.paginator = this.paginator;
        this.dataSource.sort = this.sort;
      } else {
        this.displayedColumns = [];
        this.dataSource = new MatTableDataSource<any>([]);
      }
      this.isLoading = false;
    });
  }
}
