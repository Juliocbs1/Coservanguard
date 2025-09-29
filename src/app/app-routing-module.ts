import { NgModule } from '@angular/core';
import { RouterModule, Routes } from '@angular/router';
import { ClienteInterface } from './cliente-interface/cliente-interface';
import { SedeInterface } from './sede-interface/sede-interface';

const routes: Routes = [
  {path: 'clientes', component: ClienteInterface},
  {path: 'sedes', component: SedeInterface}
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule { }
