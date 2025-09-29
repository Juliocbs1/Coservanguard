import { Component, OnInit, ViewChild } from '@angular/core';
import { MatDialog } from '@angular/material/dialog';
import { FormCrearCliente } from '../form-crear-cliente/form-crear-cliente';
import { MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { HttpClient } from '@angular/common/http';
import { MatTableDataSource } from '@angular/material/table';


@Component({
  selector: 'app-cliente-interface',
  standalone: false,
  templateUrl: './cliente-interface.html',
  styleUrls: ['./cliente-interface.css'] 
})
export class ClienteInterface implements OnInit{
  public clientes: any;
  public clientesDataSource: any;
  displayedColumns: string[] = ['nombre', 'nit', 'telefono', 'email'];

  /**
   * Decorador que permite acceder a un componente del DOM
   */
  @ViewChild(MatPaginator) paginator!: MatPaginator;
  @ViewChild(MatSort) sort!: MatSort;

    constructor(
    private http: HttpClient, 
    public dialog: MatDialog
  ) {}
  ngOnInit(): void {
    this.http.get("http://localhost:8080/api/cliente/list-cliente").subscribe({
      next: data =>{
        this.clientes = data;
        this.clientesDataSource = new MatTableDataSource(this.clientes);
        this.clientesDataSource.paginator = this.paginator;
        this.clientesDataSource.sort = this.sort;
      },
      error: err => {
        console.log(err);
      }
      
    });
  }

  
  openCreateCliente(): void {
    
    const dialogRef = this.dialog.open(FormCrearCliente, {
      width: '400px'
    });

    dialogRef.afterClosed().subscribe(result => {
      console.log('El diálogo fue cerrado');
      if (result) {
        console.log('Datos recibidos:', result);
      }
    });

  }
}