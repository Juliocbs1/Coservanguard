package com.co.coservanguard_backend.dto;



public class SedeClienteDTO {

    private String sede;

    private String direccion;

    private Integer  id_cliente;

    public SedeClienteDTO() {}

    public SedeClienteDTO(String sede, String direccion, Integer id_cliente) {
        this.sede = sede;
        this.direccion = direccion;
        this.id_cliente = id_cliente;
    }

    public String getSede() {
        return sede;
    }

    public void setSede(String sede) {
        this.sede = sede;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public Integer getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(Integer id_cliente) {
        this.id_cliente = id_cliente;
    }
}
