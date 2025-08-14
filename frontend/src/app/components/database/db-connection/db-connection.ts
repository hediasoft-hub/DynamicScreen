import { Component, EventEmitter, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { DatabaseService } from '../../../services/database';

@Component({
  selector: 'app-db-connection',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,
    MatCardModule,
    MatFormFieldModule,
    MatInputModule,
    MatButtonModule
  ],
  templateUrl: './db-connection.html',
  styleUrl: './db-connection.css'
})
export class DbConnectionComponent {
  @Output() connected = new EventEmitter<void>();
  connectionForm: FormGroup;
  errorMessage: string | null = null;

  constructor(
    private fb: FormBuilder,
    private databaseService: DatabaseService
  ) {
    this.connectionForm = this.fb.group({
      url: ['jdbc:sqlserver://localhost:1433;databaseName=your_db;encrypt=true;trustServerCertificate=true', Validators.required],
      username: ['', Validators.required],
      password: ['', Validators.required]
    });
  }

  onSubmit(): void {
    if (this.connectionForm.valid) {
      this.errorMessage = null;
      this.databaseService.connect(this.connectionForm.value).subscribe({
        next: () => {
          this.connected.emit();
        },
        error: (err) => {
          this.errorMessage = 'Connection failed. Please check the details and try again.';
          console.error('Connection failed', err);
        }
      });
    }
  }
}
