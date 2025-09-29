package com.co.coservanguard_backend.dto;


public class ClienteDTO {


    private String nombre;

    private Integer nit;

    private String telefono;

    private String email;


    public ClienteDTO(String nombre, Integer nit, String telefono, String email) {
        this.nombre = nombre;
        this.nit = nit;
        this.telefono = telefono;
        this.email = email;
    }

    public String getNombre() {
        return nombre;
    }


    public Integer getNit() {
        return nit;
    }


    public String getTelefono() {
        return telefono;
    }


    public String getEmail() {
        return email;
    }

}
