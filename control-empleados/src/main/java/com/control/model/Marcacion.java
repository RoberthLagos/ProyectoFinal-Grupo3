package com.control.model;

import java.util.Date;

public class Marcacion {

    private Integer idMarcacion;
    private Date fechaHora;
    private String tipo;
    private Integer idEmpleado;
    private String observacion;
    private Date createdAt;

    public Marcacion() {
    }

    public Integer getIdMarcacion() {
        return idMarcacion;
    }

    public void setIdMarcacion(Integer idMarcacion) {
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

    public Integer getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Integer idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }
}