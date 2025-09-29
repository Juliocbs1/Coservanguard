import { Component, ViewChild } from '@angular/core';
import { MatDialog } from '@angular/material/dialog';
import { FormCrearCliente } from '../form-crear-cliente/form-crear-cliente';
import { MatPaginator } from '@angular/material/paginator';


@Component({
  selector: 'app-cliente-interface',
  standalone: false,
  templateUrl: './cliente-interface.html',
  styleUrls: ['./cliente-interface.css'] 
})
export class ClienteInterface {
  public clientes: any;
  public clientesDataSource: any;
  displayedColumns: string[] = ['Nombre', 'Cedula', 'Telefono', 'Email'];

  @ViewChild(MatPaginator) paginator!: MatPaginator;

  dataSource = [
    { Nombre: 'Juan', Cedula: '123456789', Telefono: '987654321', Email: 'prueba1@gmail.com' },
    { Nombre: 'Pedro', Cedula: '987654321', Telefono: '123456789', Email: 'prueba2@gmail.com' },
    
  ];

  constructor(public dialog: MatDialog) {}

  
  openCreateCliente(): void {
    
    // 2. Se pasa el nombre de la clase del componente, no un string de ruta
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