package com.co.coservanguard_backend.dto;

public class AsignacionDTO {

    private Integer id;
    private Integer idUser;
    private Integer idPuesto;

    public AsignacionDTO() {}

    public AsignacionDTO(Integer id, Integer idUser, Integer idPuesto) {
        this.id = id;
        this.idUser = idUser;
        this.idPuesto = idPuesto;
    }
    public AsignacionDTO(Integer idUser, Integer idPuesto) {
        this.idUser = idUser;
        this.idPuesto = idPuesto;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getIdUser() {
        return idUser;
    }

    public void setIdUser(Integer idUser) {
        this.idUser = idUser;
    }

    public Integer getIdPuesto() {
        return idPuesto;
    }

    public void setIdPuesto(Integer idPuesto) {
        this.idPuesto = idPuesto;
    }
}
