package com.control.model;

import java.io.Serializable;

public class Puesto implements Serializable {

    private int idPuesto;
    private String nombre;
    private boolean activo;

    public Puesto() {
        this.activo = true;
    }

    public int getIdPuesto() {
        return idPuesto;
    }

    public void setIdPuesto(int idPuesto) {
        this.idPuesto = idPuesto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}
