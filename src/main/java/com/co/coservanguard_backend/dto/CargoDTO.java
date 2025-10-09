package com.co.coservanguard_backend.dto;

public class CargoDTO {
    private String nombre_cargo;

    public CargoDTO(){}
    public CargoDTO(String nombre_cargo) {
        this.nombre_cargo = nombre_cargo;
    }

    public String getNombre_cargo() {
        return nombre_cargo;
    }

    public void setNombre_cargo(String nombre_cargo) {
        this.nombre_cargo = nombre_cargo;
    }
}
