package com.control.model;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Marcacion implements Serializable {

    private int idMarcacion;
    private LocalDateTime fechaHora;
    private String tipo;
    private String observacion;
    private Integer idEmpleado;
    private Empleado empleado;

    public Marcacion() {
    }

    public Marcacion(int idMarcacion, LocalDateTime fechaHora, String tipo,
                     String observacion, Integer idEmpleado, Empleado empleado) {
        this.idMarcacion = idMarcacion;
        this.fechaHora = fechaHora;
        this.tipo = tipo;
        this.observacion = observacion;
        this.idEmpleado = idEmpleado;
        this.empleado = empleado;
    }

    public String getFechaHoraFormateada() {
        if (fechaHora == null) {
            return "";
        }
        return fechaHora.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    }

    public int getIdMarcacion() {
        return idMarcacion;
    }

    public void setIdMarcacion(int idMarcacion) {
        this.idMarcacion = idMarcacion;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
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

    public Integer getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(Integer idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
        if (empleado != null) {
            this.idEmpleado = empleado.getId();
        }
    }
}