import { ComponentFixture, TestBed } from '@angular/core/testing';

import { DbConnection } from './db-connection';

describe('DbConnection', () => {
  let component: DbConnection;
  let fixture: ComponentFixture<DbConnection>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      imports: [DbConnection]
    })
    .compileComponents();

    fixture = TestBed.createComponent(DbConnection);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});
