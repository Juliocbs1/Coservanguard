import { Component } from '@angular/core';
import { MatDialog } from '@angular/material/dialog';
import { FormCrearSede } from '../form-crear-sede/form-crear-sede';

@Component({
  selector: 'app-sede-interface',
  standalone: false,
  templateUrl: './sede-interface.html',
  styleUrl: './sede-interface.css'
})
export class SedeInterface {

      displayedColumns: string[] = ['Cliente','Sede', 'Direccion'];

  dataSource = [
    { Cliente: 'Cliente1', Sede: 'Sede1', Direccion: 'Calle1'},
    { Cliente: 'Cliente2', Sede: 'Sede2', Direccion: 'Calle2'}
  
  ];

  constructor(public dialog: MatDialog) {}

  
  openCreateSede(): void {
    
    const dialogRef = this.dialog.open(FormCrearSede, {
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
