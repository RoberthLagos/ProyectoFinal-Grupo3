package com.control.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Marcacion implements Serializable {

    private Integer id;
    private Empleado empleado; // Aquí conectamos la marcación con el empleado
    private LocalDateTime fechaHora; // Guarda fecha y hora exacta
    private String tipo; // "ENTRADA" o "SALIDA"

    public Marcacion() {
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Empleado getEmpleado() {
        return empleado;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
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
}
