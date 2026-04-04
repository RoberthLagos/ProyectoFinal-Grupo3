package com.control.model;

import java.io.Serializable;
import java.util.Date;

public class Marcacion implements Serializable {

    private int idMarcacion;
    private Date fechaHora;
    private String tipo;
    private String observacion;
    private int idEmpleado;
    private String nombreEmpleado;
    private boolean activo;

    public Marcacion() {
        this.activo = true;
        this.fechaHora = new Date();
    }

    public int getIdMarcacion() {
        return idMarcacion;
    }

    public void setIdMarcacion(int idMarcacion) {
        this.idMarcacion = idMarcacion;
    }

    public Date getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(Date fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getNombreEmpleado() {
        return nombreEmpleado;
    }

    public void setNombreEmpleado(String nombreEmpleado) {
        this.nombreEmpleado = nombreEmpleado;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
}