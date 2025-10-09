package com.co.coservanguard_backend.dto;



public class PuestoDTO {

    private String puesto;

    private Integer id_sede;


    public PuestoDTO(String puesto, Integer id_sede) {
        this.puesto = puesto;
        this.id_sede = id_sede;
    }

    public String getPuesto() {
        return puesto;
    }



    public Integer getId_sede() {
        return id_sede;
    }

}
